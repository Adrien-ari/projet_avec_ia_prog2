package org.example.trasactionprojet.Controller;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.example.trasactionprojet.Model.TransactionType;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class TransactionRequest {
    private String accountId;
    private TransactionType transactionType;
    private BigDecimal amount;
    private String reason;
}
