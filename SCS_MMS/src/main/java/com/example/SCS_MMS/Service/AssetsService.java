package com.example.SCS_MMS.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.SCS_MMS.DAO.AssetsDAO;
import com.example.SCS_MMS.Model.AssetsEntity;

@Service
@Transactional(readOnly = true)
public class AssetsService {
    final private AssetsDAO assetsDao;

    public AssetsService(AssetsDAO assetsDao) {
        this.assetsDao = assetsDao;
    }

    @Transactional
    public AssetsEntity create(AssetsEntity asset) {
        asset.setAssetId(null);
        return assetsDao.save(asset);
    }

    public List<AssetsEntity> findAll() {
        return assetsDao.findAll();
    }

    public AssetsEntity findById(Long id) {
        return assetsDao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Asset not found"));
    }

    @Transactional
    public AssetsEntity update(Long id, AssetsEntity asset) {
        findById(id);
        asset.setAssetId(id);
        return assetsDao.save(asset);
    }

    @Transactional
    public void delete(Long id) {
        findById(id);
        assetsDao.deleteById(id);
    }

    public List<AssetsEntity> findByDepartmentId(Long departmentId) {
        return assetsDao.findByDepartmentId(departmentId);
    }

    public List<AssetsEntity> findByType(String assetType) {
        return assetsDao.findByType(assetType);
    }

    public List<AssetsEntity> findByStatus(String assetStatus) {
        return assetsDao.findByStatus(assetStatus);
    }
}
