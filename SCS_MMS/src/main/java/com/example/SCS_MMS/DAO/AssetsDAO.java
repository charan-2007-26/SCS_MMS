package com.example.SCS_MMS.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.SCS_MMS.Model.AssetsEntity;
import com.example.SCS_MMS.Repository.AssetsRepository;

@Component
public class AssetsDAO {
    final private AssetsRepository assetsRepository;

    public AssetsDAO(AssetsRepository assetsRepository) {
        this.assetsRepository = assetsRepository;
    }

    public AssetsEntity save(AssetsEntity asset) {
        return assetsRepository.save(asset);
    }

    public List<AssetsEntity> findAll() {
        return assetsRepository.findAll();
    }

    public Optional<AssetsEntity> findById(Long id) {
        return assetsRepository.findById(id);
    }

    public void deleteById(Long id) {
        assetsRepository.deleteById(id);
    }

    public List<AssetsEntity> findByDepartmentId(Long departmentId) {
        return assetsRepository.findByDepartmentDepartmentId(departmentId);
    }

    public List<AssetsEntity> findByType(String assetType) {
        return assetsRepository.findByAssetType(assetType);
    }

    public List<AssetsEntity> findByStatus(String assetStatus) {
        return assetsRepository.findByAssetStatus(assetStatus);
    }
}
