package org.example.trasactionprojet.Controller;

import org.example.trasactionprojet.Model.Transaction;
import org.example.trasactionprojet.Model.TransactionType;
import org.example.trasactionprojet.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.util.List;

@RestController
public class TransactionController {
    private final TransactionService transactionService;

    @Autowired
    public TransactionController(TransactionService ts) { this.transactionService = ts; }

    @GetMapping("/transactions")
    public List<Transaction> getTransactions(@RequestParam(value="type", required=false) TransactionType type) {
        return transactionService.getTransactions(java.util.Optional.ofNullable(type));
    }

    @GetMapping("/accounts/{id}/transactions")
    public List<Transaction> getAccountTransactions(@PathVariable("id") String accountId) {
        return transactionService.getTransactionsForAccount(accountId);
    }

    @PostMapping("/transaction")
    public ResponseEntity<Transaction> createTransaction(@RequestBody TransactionRequest req) {
        try {
            Transaction t = transactionService.createTransaction(req.getAccountId(), req.getTransactionType(), req.getAmount(), req.getReason());
            return ResponseEntity.status(HttpStatus.CREATED).body(t);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @GetMapping("/account/{id}/balance")
    public BalanceResponse getBalance(@PathVariable("id") String accountId) {
        java.math.BigDecimal balance = transactionService.getBalance(accountId);
        return new BalanceResponse(accountId, balance);
    }
}
