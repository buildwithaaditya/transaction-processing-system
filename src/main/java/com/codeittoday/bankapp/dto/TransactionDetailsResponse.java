package com.codeittoday.bankapp.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.codeittoday.bankapp.entity.TransferStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDetailsResponse {

    private Long transactionId;

    private String senderAccountNumber;

    private String receiverAccountNumber;

    private BigDecimal amount;

    private TransferStatus status;

    private LocalDateTime timestamp;
}