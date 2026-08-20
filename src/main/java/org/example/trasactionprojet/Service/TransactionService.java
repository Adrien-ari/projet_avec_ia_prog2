package org.example.trasactionprojet.Service;

import org.example.trasactionprojet.Model.Transaction;
import org.example.trasactionprojet.Model.TransactionType;
import org.example.trasactionprojet.Repository.TransactionRepository;
import org.example.trasactionprojet.Repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.Optional;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    @Autowired
    public TransactionService(TransactionRepository tr, AccountRepository ar) {
        this.transactionRepository = tr;
        this.accountRepository = ar;
    }

    public Transaction createTransaction(String accountId, TransactionType type, BigDecimal amount, String reason) {
        // ensure account exists
        if (accountRepository.findById(accountId) == null) {
            throw new IllegalArgumentException("Account not found: " + accountId);
        }
        Transaction t = new Transaction(UUID.randomUUID().toString(), accountId, Instant.now(), type, amount, reason);
        return transactionRepository.save(t);
    }

    public List<Transaction> getTransactions(Optional<TransactionType> type) {
        return type.map(transactionRepository::findByType).orElseGet(transactionRepository::findAll);
    }

    public List<Transaction> getTransactionsForAccount(String accountId) {
        return transactionRepository.findByAccount(accountId);
    }

    public BigDecimal getBalance(String accountId) {
        List<Transaction> list = getTransactionsForAccount(accountId);
        BigDecimal balance = BigDecimal.ZERO;
        for (Transaction t : list) {
            if (t.getTransactionType() == TransactionType.IN) {
                balance = balance.add(t.getAmount());
            } else {
                balance = balance.subtract(t.getAmount());
            }
        }
        return balance;
    }
}
