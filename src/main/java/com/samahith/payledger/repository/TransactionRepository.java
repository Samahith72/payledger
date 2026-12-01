package com.samahith.payledger.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.samahith.payledger.domain.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    

}
