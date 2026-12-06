package com.digitalbank.service;

import com.digitalbank.model.Account;
import com.digitalbank.repository.AccountRepository;
import org.springframework.stereotype.Service;
import com.digitalbank.model.AccountType;
import com.digitalbank.exception.AccountNotFoundException;


import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(String name, BigDecimal balance, AccountType accountType) {
        Account account = new Account();
        account.setName(name);
        account.setBalance(balance);
        account.setAccountType(accountType);

        return accountRepository.save(account);
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));
                //.orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
    }

    public Account updateAccount(Long id, String name, BigDecimal balance, AccountType accountType)
    {
        Account existingAccount = accountRepository.findById(id).orElseThrow(() ->
            new RuntimeException("Account not found with id: " + id)
            );
        existingAccount.setName(name);
        existingAccount.setBalance(balance);
        existingAccount.setAccountType(accountType);

        return accountRepository.save(existingAccount);

    }

    public void deleteAccount(Long id)
    {
        Account existingAccount = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id:" + id)
                );
        accountRepository.delete(existingAccount);

    }

}
