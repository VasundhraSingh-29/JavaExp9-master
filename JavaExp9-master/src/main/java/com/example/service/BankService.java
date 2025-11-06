package com.example.service;

import com.example.entity.Account;
import com.example.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankService {

    private final AccountRepository repo;

    public BankService(AccountRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public String transfer(int fromAcc, int toAcc, double amount) {
        Account a1 = repo.findById(fromAcc).orElseThrow();
        Account a2 = repo.findById(toAcc).orElseThrow();

        a1.setBalance(a1.getBalance() - amount);
        a2.setBalance(a2.getBalance() + amount);

        repo.save(a1);
        repo.save(a2);

        return "Transaction Successful!";
    }
}
