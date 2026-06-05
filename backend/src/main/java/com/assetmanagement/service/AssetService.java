package com.assetmanagement.service;

import com.assetmanagement.entity.Asset;
import com.assetmanagement.repository.AssetRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AssetService {

    private final AssetRepository assetRepository;

    public AssetService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    public List<Asset> getAvailableAssetsByCategory(String category) {
        if (category == null || category.isBlank()) {
            return assetRepository.findByAssetStatus("AVAILABLE");
        }
        return assetRepository.findByCategoryIgnoreCaseAndAssetStatus(category, "AVAILABLE");
    }

    public Asset createAsset(Asset asset) {
        asset.setAssetCode(generateNextAssetCode());
        if (asset.getAssetStatus() == null || asset.getAssetStatus().isBlank()) {
            asset.setAssetStatus("AVAILABLE");
        }
        return assetRepository.save(asset);
    }

    public Asset updateAsset(Long id, Asset updatedAsset) {
        Optional<Asset> optionalAsset = assetRepository.findById(id);
        if (optionalAsset.isEmpty()) {
            return null;
        }

        Asset asset = optionalAsset.get();
        asset.setAssetName(updatedAsset.getAssetName());
        asset.setCategory(updatedAsset.getCategory());
        asset.setBrand(updatedAsset.getBrand());
        asset.setPurchaseDate(updatedAsset.getPurchaseDate());
        asset.setWarrantyDate(updatedAsset.getWarrantyDate());
        if (updatedAsset.getAssetStatus() != null && !updatedAsset.getAssetStatus().isBlank()) {
            asset.setAssetStatus(updatedAsset.getAssetStatus());
        }
        if (updatedAsset.getAssetCondition() != null && !updatedAsset.getAssetCondition().isBlank()) {
            asset.setAssetCondition(updatedAsset.getAssetCondition());
        }

        return assetRepository.save(asset);
    }

    public boolean deleteAsset(Long id) {
        if (!assetRepository.existsById(id)) {
            return false;
        }
        assetRepository.deleteById(id);
        return true;
    }

    private String generateNextAssetCode() {
        int nextNumber = 101;
        Optional<Asset> latestAsset = assetRepository.findTopByOrderByAssetIdDesc();
        if (latestAsset.isPresent() && latestAsset.get().getAssetCode() != null) {
            String currentCode = latestAsset.get().getAssetCode().replace("AST", "").trim();
            try {
                nextNumber = Integer.parseInt(currentCode) + 1;
            } catch (NumberFormatException ignored) {
                nextNumber = 101;
            }
        }

        String generatedCode = "AST" + nextNumber;
        while (assetRepository.existsByAssetCode(generatedCode)) {
            nextNumber++;
            generatedCode = "AST" + nextNumber;
        }
        return generatedCode;
    }
}
