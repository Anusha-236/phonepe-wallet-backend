package org.example.phonepaybackend.controller;

import org.example.phonepaybackend.model.Transaction;
import org.example.phonepaybackend.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wallet")
public class WalletController {

    @Autowired
    private WalletService walletService;

    // Send Money
    @PostMapping("/send")
    public String sendMoney(@RequestParam Long senderId,
                            @RequestParam Long receiverId,
                            @RequestParam double amount){

        return walletService.sendMoney(senderId, receiverId, amount);
    }

    // Add Money
    @PostMapping("/add")
    public String addMoney(@RequestParam Long userId,
                           @RequestParam double amount){

        return walletService.addMoney(userId, amount);
    }

    // Check Balance
    @GetMapping("/balance")
    public double balance(@RequestParam Long userId){

        return walletService.checkBalance(userId);
    }

    // Transaction History
    @GetMapping("/transactions")
    public List<Transaction> history(@RequestParam Long userId){

        return walletService.getTransactionHistory(userId);
    }
}