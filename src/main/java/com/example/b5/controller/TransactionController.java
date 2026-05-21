package com.example.b5.controller;

import com.example.b5.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/api/transaction")
    public ResponseEntity<String> executeTransaction(@RequestParam String wallet, @RequestParam double amount) {
        String result = transactionService.performTransaction(wallet, amount);
        return ResponseEntity.ok(result);
    }
}