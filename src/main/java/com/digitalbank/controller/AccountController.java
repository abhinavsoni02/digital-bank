package com.digitalbank.controller;

import com.digitalbank.dto.AccountRequestDTO;
import com.digitalbank.model.Account;
import com.digitalbank.service.AccountService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;


@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // CREATE
    @PostMapping
    public Account createAccount(@Valid @RequestBody AccountRequestDTO request) {

        return accountService.createAccount(
                request.getName(),
                request.getBalance(),
                request.getAccountType()
        );
    }

    // GET ALL
    @GetMapping
    public List<Account> getAllAccounts() {

        return accountService.getAllAccounts();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id) {
        return accountService.getAccountById(id);

    }
    //  UPDATE
    @PutMapping("/{id}")
    public Account updateAccount(
            @PathVariable Long id,
            @Valid @RequestBody AccountRequestDTO request) {

        return accountService.updateAccount(
                id,
                request.getName(),
                request.getBalance(),
                request.getAccountType()
        );
    }

    //  DELETE
    @DeleteMapping("/{id}")
    public void deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
    }
}