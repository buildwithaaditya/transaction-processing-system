package com.codeittoday.bankapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codeittoday.bankapp.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{
	public List<Transaction>
	findBySenderAccount_AccountNumber(
	        String accountNumber
	);
}
