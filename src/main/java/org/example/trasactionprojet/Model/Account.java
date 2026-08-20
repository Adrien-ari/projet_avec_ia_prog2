package org.example.trasactionprojet.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Account {
    private String id;
    private AccountType accountType;
}
