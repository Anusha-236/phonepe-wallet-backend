package org.example.phonepaybackend.service;

import org.example.phonepaybackend.model.Transaction;
import org.example.phonepaybackend.model.Wallet;
import org.example.phonepaybackend.repository.TransactionRepository;
import org.example.phonepaybackend.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    // ---------------- ADD MONEY ----------------

    public String addMoney(Long userId, double amount){

        Wallet wallet = walletRepository.findByUserId(userId);

        if(wallet == null){
            return "Wallet not found";
        }

        wallet.setBalance(wallet.getBalance() + amount);

        walletRepository.save(wallet);

        return "Money added successfully";
    }

    // ---------------- CHECK BALANCE ----------------

    public double checkBalance(Long userId){

        Wallet wallet = walletRepository.findByUserId(userId);

        if(wallet == null){
            throw new RuntimeException("Wallet not found");
        }

        return wallet.getBalance();
    }

    // ---------------- SEND MONEY ----------------

    @Transactional
    public String sendMoney(Long senderId, Long receiverId, double amount){

        Wallet senderWallet = walletRepository.findByUserId(senderId);
        Wallet receiverWallet = walletRepository.findByUserId(receiverId);

        if(senderWallet == null || receiverWallet == null){
            return "Wallet not found";
        }

        if(senderWallet.getBalance() < amount){
            return "Insufficient balance";
        }

        // deduct money
        senderWallet.setBalance(senderWallet.getBalance() - amount);

        // add money
        receiverWallet.setBalance(receiverWallet.getBalance() + amount);

        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);

        Transaction transaction =
                new Transaction(senderId, receiverId, amount, "SUCCESS");

        transactionRepository.save(transaction);

        return "Money transferred successfully";
    }

    // ---------------- TRANSACTION HISTORY ----------------

    public List<Transaction> getTransactionHistory(Long userId){

        return transactionRepository
                .findBySenderIdOrReceiverId(userId, userId);
    }
}