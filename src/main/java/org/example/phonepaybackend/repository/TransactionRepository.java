package org.example.phonepaybackend.repository;

import org.example.phonepaybackend.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Get transactions where user is sender or receiver
    List<Transaction> findBySenderIdOrReceiverId(Long senderId, Long receiverId);

}