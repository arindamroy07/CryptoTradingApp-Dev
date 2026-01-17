package com.arindam.cryptoTrading.service;

import com.arindam.cryptoTrading.domain.WalletTransactionType;
import com.arindam.cryptoTrading.model.Wallet;
import com.arindam.cryptoTrading.model.WalletTransaction;
import com.arindam.cryptoTrading.repository.WalletTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WalletTransactionService {
    @Autowired
    private WalletTransactionRepository walletTransactionRepository;

    public WalletTransaction createTransaction(Wallet wallet, WalletTransactionType type, String transferId, String purpose, Long amount) {
        WalletTransaction transaction = new WalletTransaction();
        transaction.setWallet(wallet);
        transaction.setDate(LocalDate.now());
        transaction.setType(type);
        transaction.setTransferId(transferId);
        transaction.setPurpose(purpose);
        transaction.setAmount(amount);
        return walletTransactionRepository.save(transaction);
    }

    public List<WalletTransaction> getTransactions(Wallet wallet, WalletTransactionType type) {
        return walletTransactionRepository.findByWalletOrderByDateDesc(wallet);
    }
}
