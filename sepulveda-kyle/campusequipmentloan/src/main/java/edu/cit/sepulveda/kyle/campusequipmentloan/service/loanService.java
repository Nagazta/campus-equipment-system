package edu.cit.sepulveda.kyle.campusequipmentloan.service;

import edu.cit.sepulveda.kyle.campusequipmentloan.entity.loanEntity;
import java.util.List;

public interface loanService {
    loanEntity createLoan(loanEntity loan);
    List<loanEntity> getAllLoans();
    loanEntity getLoanById(Long id);
    loanEntity returnLoan(Long id, loanEntity loanDetails);
    loanEntity updateLoan(Long id, loanEntity loanDetails);
    void deleteLoan(Long id);
}
