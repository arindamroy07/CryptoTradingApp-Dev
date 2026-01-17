package com.arindam.cryptoTrading.repository;

import com.arindam.cryptoTrading.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssetsRepository extends JpaRepository<Asset, Long> {
   List<Asset> findByUserId(Long userId);
   Asset findByUserIdAndCoinId(Long userId, String coinId);
   Asset findByIdAndUserId(Long assetId, Long userId);
}
