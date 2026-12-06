package com.easybank.loanservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.UUID;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "Loan")
@Data
public class Loan extends  BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID loanId;

    private String mobileNumber;

    private String loanNumber;

    private String loanType;

    private BigDecimal loanAmount;

    private BigDecimal totalLoan;

    private BigDecimal amountPaid;

    private BigDecimal outstandingAmount;

}
