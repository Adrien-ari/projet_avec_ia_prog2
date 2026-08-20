package org.example.trasactionprojet.Repository;

import org.example.trasactionprojet.Model.Account;
import org.example.trasactionprojet.Model.AccountType;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class AccountRepository {
    private final Map<String, Account> accounts = new ConcurrentHashMap<>();

    public AccountRepository() {
        // sample accounts
        accounts.put("acc-1", new Account("acc-1", AccountType.STANDARD));
        accounts.put("acc-2", new Account("acc-2", AccountType.GOLD));
    }

    public Account findById(String id) {
        return accounts.get(id);
    }

    public void save(Account a) {
        accounts.put(a.getId(), a);
    }
}
