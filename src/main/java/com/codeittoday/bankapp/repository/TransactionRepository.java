package com.codeittoday.bankapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codeittoday.bankapp.entity.Transaction;
import com.codeittoday.bankapp.entity.User;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{

	public Transaction findBySender(User senderUser);
	public Transaction findByReciever(User recieverUser);
	
}
