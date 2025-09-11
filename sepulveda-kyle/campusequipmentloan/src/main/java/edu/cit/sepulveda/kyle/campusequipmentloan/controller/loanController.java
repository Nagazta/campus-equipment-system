package edu.cit.sepulveda.kyle.campusequipmentloan.controller;

import edu.cit.sepulveda.kyle.campusequipmentloan.entity.loanEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import edu.cit.sepulveda.kyle.campusequipmentloan.service.loanService;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.loanEntity;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class loanController {
    @Autowired
    private loanService loanService;

    @PostMapping("/loans")
    public loanEntity createLoan(@RequestBody loanEntity loan) {
        return loanService.createLoan(loan);
    }

    @PostMapping("/loans/{id}/return")
    public loanEntity returnLoan(@PathVariable Long id) {
        return loanService.returnLoan(id);
    }

    @GetMapping("/loans")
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

