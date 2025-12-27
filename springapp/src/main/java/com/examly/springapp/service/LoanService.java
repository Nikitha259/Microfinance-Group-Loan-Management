package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Customer;
import com.examly.springapp.model.Loan;
import com.examly.springapp.model.LoanType;
import com.examly.springapp.repository.CustomerRepo;
import com.examly.springapp.repository.LoanRepo;
import com.examly.springapp.repository.LoanTypeRepo;

@Service
public class LoanService {

private final LoanRepo loanRepo;
private final CustomerRepo customerRepo;
private final LoanTypeRepo loanTypeRepo;

public LoanService(LoanRepo loanRepo, CustomerRepo customerRepo, LoanTypeRepo loanTypeRepo) {
this.loanRepo = loanRepo;
this.customerRepo = customerRepo;
this.loanTypeRepo = loanTypeRepo;
}

public Loan addLoan(Loan loan) {

if (loan.getCustomer() != null && loan.getCustomer().getCustomerId() != null) {
Customer c = customerRepo.findById(loan.getCustomer().getCustomerId()).orElse(null);
loan.setCustomer(c);
}

if (loan.getLoanType() != null && loan.getLoanType().getLoanTypeId() != null) {
LoanType lt = loanTypeRepo.findById(loan.getLoanType().getLoanTypeId()).orElse(null);
loan.setLoanType(lt);
}

return loanRepo.save(loan);
}

public List<Loan> getAllLoans() {
return loanRepo.findAll();
}

public Loan getLoanById(Long id) {
return loanRepo.findById(id).orElse(null);
}

public Loan updateLoan(Long id, Loan updated) {
Loan existing = loanRepo.findById(id).orElse(null);
if (existing == null) return null;

existing.setLoanAmount(updated.getLoanAmount());
existing.setInterestRate(updated.getInterestRate());
existing.setTenureMonths(updated.getTenureMonths());
existing.setStatus(updated.getStatus());

if (updated.getCustomer() != null && updated.getCustomer().getCustomerId() != null) {
Customer c = customerRepo.findById(updated.getCustomer().getCustomerId()).orElse(null);
existing.setCustomer(c);
}

if (updated.getLoanType() != null && updated.getLoanType().getLoanTypeId() != null) {
LoanType lt = loanTypeRepo.findById(updated.getLoanType().getLoanTypeId()).orElse(null);
existing.setLoanType(lt);
}

return loanRepo.save(existing);
}

public List<Loan> getLoansByStatus(String status) {
return loanRepo.findByStatus(status);
}
}