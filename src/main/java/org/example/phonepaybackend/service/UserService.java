package org.example.phonepaybackend.service;

import org.example.phonepaybackend.model.User;
import org.example.phonepaybackend.model.Wallet;
import org.example.phonepaybackend.repository.UserRepository;
import org.example.phonepaybackend.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WalletRepository walletRepository;

    public User register(User user){

        User savedUser = userRepository.save(user);

        Wallet wallet = new Wallet();
        wallet.setUserId(savedUser.getId());
        wallet.setBalance(0);

        walletRepository.save(wallet);

        return savedUser;
    }
}