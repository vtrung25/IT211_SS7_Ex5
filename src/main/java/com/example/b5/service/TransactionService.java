package com.example.b5.service;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public String performTransaction(String walletAddress, double amount) {
        return "SUCCESS: Đã chuyển " + amount + " USD tới ví " + walletAddress;
    }
}