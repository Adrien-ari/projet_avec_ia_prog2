package org.example.trasactionprojet.Repository;

import org.example.trasactionprojet.Model.Transaction;
import org.example.trasactionprojet.Model.TransactionType;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class TransactionRepository {
    private final List<Transaction> transactions = Collections.synchronizedList(new ArrayList<>());
    private final Map<String, List<Transaction>> byAccount = new ConcurrentHashMap<>();

    public Transaction save(Transaction t) {
        transactions.add(t);
        byAccount.computeIfAbsent(t.getAccountId(), k -> Collections.synchronizedList(new ArrayList<>())).add(t);
        return t;
    }

    public List<Transaction> findAll() {
        synchronized (transactions) {
            return new ArrayList<>(transactions);
        }
    }

    public List<Transaction> findByType(TransactionType type) {
        return findAll().stream().filter(t -> t.getTransactionType() == type).collect(Collectors.toList());
    }

    public List<Transaction> findByAccount(String accountId) {
        return byAccount.getOrDefault(accountId, Collections.emptyList());
    }
}
