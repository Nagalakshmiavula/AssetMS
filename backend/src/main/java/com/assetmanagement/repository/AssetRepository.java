package com.assetmanagement.repository;

import com.assetmanagement.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    List<Asset> findByAssetStatus(String assetStatus);

    List<Asset> findByCategoryIgnoreCaseAndAssetStatus(String category, String assetStatus);

    Optional<Asset> findTopByOrderByAssetIdDesc();

    boolean existsByAssetCode(String assetCode);
}
