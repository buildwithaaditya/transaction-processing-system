package com.codeittoday.bankapp.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="transaction")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

	@GeneratedValue(strategy= GenerationType.IDENTITY)
	@Id
	private long id;
	
	private String transactionReference;
	
	@JoinColumn(name ="sender_account_id")
	@ManyToOne
	private Account senderAccount;
	
	@JoinColumn(name ="reciever_account_id")
	@ManyToOne
	private Account recieverAccount;
	private BigDecimal amount; 
	
	@Enumerated(EnumType.STRING)
	private TransferStatus status;
	private LocalDateTime createdAt; 
}
