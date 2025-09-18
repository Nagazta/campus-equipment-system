package edu.cit.sepulveda.kyle.campusequipmentloan.controller;

import edu.cit.sepulveda.kyle.campusequipmentloan.entity.loanEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import edu.cit.sepulveda.kyle.campusequipmentloan.entity.studentEntity;

import edu.cit.sepulveda.kyle.campusequipmentloan.service.loanService;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.loanEntity;
import edu.cit.sepulveda.kyle.campusequipmentloan.repository.loanRepo;

import edu.cit.sepulveda.kyle.campusequipmentloan.entity.equipmentEntity;
import  edu.cit.sepulveda.kyle.campusequipmentloan.repository.equipmentRepo;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class loanController {
    @Autowired
    private loanService loanService;
    @Autowired
    private loanRepo loanRepo;
    @Autowired
    private equipmentRepo equipmentRepo;


    @PostMapping("/loans")
    public Object createLoan(@RequestBody loanEntity loan) {
        studentEntity student = loan.getStudent();
        equipmentEntity equipment = loan.getEquipment();

        int activeLoans = loanRepo.countByStudentAndStatus(student, "Borrowed");

        if (activeLoans >= 2) {
            return new Object() {
                public final String message = "Student already has 2 active loans.";
            };
        }

        boolean alreadyBorrowed = loanRepo.existsByStudentAndEquipmentAndStatus(
                student, loan.getEquipment(), "Borrowed"
        );

        if (alreadyBorrowed) {
            return new Object() {
                public final String message = "Student already borrowed this equipment.";
            };
        }
        equipmentEntity dbEquipment = equipmentRepo.findById(equipment.getEquipment_id())
                .orElse(null);

        if (dbEquipment == null) {
            return new Object() {
                public final String message = "Equipment not found.";
            };
        }

        loanEntity createdLoan = loanService.createLoan(loan);
        return createdLoan;
    }


    @PostMapping("/loans/{id}/return")
    public Object returnLoan(@PathVariable Long id, @RequestBody loanEntity loanDetails) {
        loanEntity returnedLoan = loanService.returnLoan(id, loanDetails);

        if (returnedLoan == null) {
            return new Object() {
                public final String message = "No loan exists";
            };
        }

        return returnedLoan;
    }


    @GetMapping("/AllLoans")
    public List<loanEntity> getAllLoans() {
        return loanService.getAllLoans();
    }


    @GetMapping("/loans/{id}")
    public loanEntity getLoanById(@PathVariable Long id) {
        return loanService.getLoanById(id);
    }

    @PutMapping("/loans/{id}")
    public loanEntity updateLoan(@PathVariable Long id, @RequestBody loanEntity loanDetails) {
        return loanService.updateLoan(id, loanDetails);
    }

    @DeleteMapping("/loans/{id}")
    public String deleteLoan(@PathVariable Long id) {
        loanService.deleteLoan(id);
        return "Loan record with ID " + id + " deleted successfully";
    }
}

