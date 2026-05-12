package com.codeittoday.bankapp.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TransactionRequest {

	private String senderAccountNumber;
	private String recieverAccountNumber;
	private BigDecimal amount;
	
}
