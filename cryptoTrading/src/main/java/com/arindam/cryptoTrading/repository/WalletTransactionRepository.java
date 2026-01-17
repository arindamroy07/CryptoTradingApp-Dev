package com.arindam.cryptoTrading.repository;

import com.arindam.cryptoTrading.model.Wallet;
import com.arindam.cryptoTrading.model.WalletTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, Long> {
    List<WalletTransaction> findByWalletOrderByDateDesc(Wallet wallet);
}
