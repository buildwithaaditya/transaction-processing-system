package com.codeittoday.bankapp.entity;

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
	
	@JoinColumn(name ="sender_user_id")
	@ManyToOne
	private User sender;
	
	@JoinColumn(name ="reciever_user_id")
	@ManyToOne
	private User reciever;
	private double amout; 
	
	@Enumerated(EnumType.STRING)
	private TransferStatus status;
	private LocalDateTime timestamp; 
}
