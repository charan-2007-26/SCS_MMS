package com.example.SCS_MMS.DAO;

import org.springframework.stereotype.Component;

import com.example.SCS_MMS.Repository.AssetsRepository;

@Component
public class AssetsDAO {
    final private AssetsRepository assetsRepository;

    public AssetsDAO(AssetsRepository assetsRepository) {
        this.assetsRepository = assetsRepository;
    }
    
}
