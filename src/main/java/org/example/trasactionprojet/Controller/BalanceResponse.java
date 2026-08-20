package org.example.trasactionprojet.Controller;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
public class BalanceResponse {
    private String accountId;
    private BigDecimal balance;
}
