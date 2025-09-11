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

    // ========== RULE 1 & 2 ==========
    @Override
    public loanEntity createLoan(loanEntity loan) {
        studentEntity student = loan.getStudent();

        int activeLoans = loanRepo.countByStudentAndStatus(student, "Borrowed");
        if (activeLoans >= 2) {
            throw new RuntimeException("Student already has 2 active loans.");
        }

        loan.setStartDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(7)); // 7-day loan
        loan.setStatus("Borrowed");

        equipmentEntity equipment = equipmentRepo.findById(loan.getEquipment().getEquipment_id())
                .orElseThrow(() -> new RuntimeException("Equipment not found"));

        equipment.setAvailability(false);
        equipmentRepo.save(equipment);

        loan.setEquipment(equipment);
        return loanRepo.save(loan);
    }

    // ========== RULE 3 & 4 ==========
    @Override
    public loanEntity returnLoan(Long id) {
        Optional<loanEntity> optionalLoan = loanRepo.findById(id);
        if (optionalLoan.isPresent()) {
            loanEntity existingLoan = optionalLoan.get();
            LocalDate today = LocalDate.now();

            existingLoan.setReturnDate(today);
            existingLoan.setStatus("Returned");

            // Check overdue
            if (today.isAfter(existingLoan.getDueDate())) {
                long daysLate = ChronoUnit.DAYS.between(existingLoan.getDueDate(), today);
                double penalty = calculatePenalty(daysLate);
                existingLoan.setPenalty(penalty); // 💰 save penalty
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

    // Strategy Pattern (can add more penalty rules later)
    private double calculatePenalty(long daysLate) {
        return daysLate * 50.0; // ₱50/day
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
