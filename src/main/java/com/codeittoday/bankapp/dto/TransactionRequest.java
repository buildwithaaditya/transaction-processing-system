package com.codeittoday.bankapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TransactionRequest {

	private long senderId;
	private long recieverId;
	private double amount;
	
}
