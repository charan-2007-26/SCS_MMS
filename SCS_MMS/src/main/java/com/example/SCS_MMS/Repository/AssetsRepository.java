package com.example.SCS_MMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SCS_MMS.Model.AssetsEntity;

@Repository
public interface AssetsRepository extends JpaRepository<AssetsEntity, Long> {
    List<AssetsEntity> findByDepartmentDepartmentId(Long departmentId);

    List<AssetsEntity> findByAssetType(String assetType);

    List<AssetsEntity> findByAssetStatus(String assetStatus);
}
