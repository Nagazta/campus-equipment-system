package edu.cit.sepulveda.kyle.campusequipmentloan.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import edu.cit.sepulveda.kyle.campusequipmentloan.repository.loanRepo;
import edu.cit.sepulveda.kyle.campusequipmentloan.repository.equipmentRepo;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.loanEntity;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.equipmentEntity;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.studentEntity;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class loanServiceImpl implements loanService {

    @Autowired
    private loanRepo loanRepo;

    @Autowired
    private equipmentRepo equipmentRepo;

    @Override
    public loanEntity createLoan(loanEntity loan) {

        if (loan.getStartDate() == null) {
            loan.setStartDate(LocalDate.now());
        }
        loan.setDueDate(loan.getStartDate().plusDays(7));

        loan.setStatus("Borrowed");

        equipmentEntity equipment = equipmentRepo.findById(loan.getEquipment().getEquipment_id())
                .orElseThrow(() -> new RuntimeException("Equipment not found"));

        equipment.setAvailability(false);
        equipmentRepo.save(equipment);

        loan.setEquipment(equipment);
        return loanRepo.save(loan);
    }

    @Override
    public loanEntity returnLoan(Long id, loanEntity loanDetails) {
        Optional<loanEntity> optionalLoan = loanRepo.findById(id);
        if (optionalLoan.isPresent()) {
            loanEntity existingLoan = optionalLoan.get();

            LocalDate returnDate = loanDetails.getReturnDate() != null
                    ? loanDetails.getReturnDate()
                    : LocalDate.now();

            existingLoan.setReturnDate(returnDate);
            existingLoan.setStatus("Returned");

            if (returnDate.isAfter(existingLoan.getDueDate())) {
                long daysLate = ChronoUnit.DAYS.between(existingLoan.getDueDate(), returnDate);
                double penalty = calculatePenalty(daysLate);
                existingLoan.setPenalty(penalty);
            } else {
                existingLoan.setPenalty(0.0);
            }

            equipmentEntity equipment = equipmentRepo.findById(existingLoan.getEquipment().getEquipment_id())
                    .orElseThrow(() -> new RuntimeException("Equipment not found"));
            equipment.setAvailability(true);
            equipmentRepo.save(equipment);

            existingLoan.setEquipment(equipment);

            return loanRepo.save(existingLoan);
        }
        return null;
    }


    private double calculatePenalty(long daysLate) {
        return daysLate * 50.0;
    }

    @Override
    public List<loanEntity> getAllLoans() {

        return loanRepo.findAll();
    }

    @Override
    public loanEntity getLoanById(Long id) {

         return loanRepo.findById(id).orElse(null);
    }

    @Override
    public loanEntity updateLoan(Long id, loanEntity loanDetails) {
        return loanRepo.findById(id).map(existingLoan -> {
            existingLoan.setEquipment(loanDetails.getEquipment());
            existingLoan.setStudent(loanDetails.getStudent());
            existingLoan.setStartDate(loanDetails.getStartDate());
            existingLoan.setDueDate(loanDetails.getDueDate());
            existingLoan.setReturnDate(loanDetails.getReturnDate());
            existingLoan.setStatus(loanDetails.getStatus());
            existingLoan.setPenalty(loanDetails.getPenalty());
            return loanRepo.save(existingLoan);
        }).orElse(null);
    }

    @Override
    public void deleteLoan(Long id) {
        loanRepo.deleteById(id);
    }

    public boolean isOverdue(loanEntity loan) {
        return "Borrowed".equals(loan.getStatus()) &&
                LocalDate.now().isAfter(loan.getDueDate());
    }
}
