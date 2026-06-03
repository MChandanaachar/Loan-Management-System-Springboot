package com.example.loanmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.loanmanagement.entity.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long> {

}