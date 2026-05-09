package com.codeittoday.bankapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TransactionResponse {

	private long transactionId;
	private String status;
	private String message;
	
}
