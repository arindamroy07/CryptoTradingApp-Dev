package com.arindam.cryptoTrading.service;


import com.arindam.cryptoTrading.model.Asset;
import com.arindam.cryptoTrading.model.Coin;
import com.arindam.cryptoTrading.model.User;
import com.arindam.cryptoTrading.repository.AssetsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetService {
    private final AssetsRepository assetRepository;

    @Autowired
    public AssetService(AssetsRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public Asset createAsset(User user, Coin coin, double quantity) {
        Asset asset = new Asset();
        asset.setQuantity(quantity);
        asset.setBuyPrice(coin.getCurrentPrice());
        asset.setCoin(coin);
        asset.setUser(user);
        return assetRepository.save(asset);
    }

    public Asset getAssetById(Long assetId) {
        return assetRepository.findById(assetId).orElseThrow(() -> new IllegalArgumentException("Asset not found"));
    }

    public List<Asset> getUsersAssets(Long userId) {
        return assetRepository.findByUserId(userId);
    }

    public Asset updateAsset(Long assetId, double quantity) throws Exception {
        Asset oldAsset=getAssetById(assetId);
        if(oldAsset==null){
            throw new Exception("Asset not found...");
        }
        oldAsset.setQuantity(quantity+ oldAsset.getQuantity());
        return assetRepository.save(oldAsset);
    }

    public Asset findAssetByUserIdAndCoinId(Long userId, String coinId) throws Exception {
        return assetRepository.findByUserIdAndCoinId(userId,coinId);
    }

    public void deleteAsset(Long assetId) {
        assetRepository.deleteById(assetId);
    }
}
