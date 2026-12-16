package com.example.SCS_MMS.Service;

import org.springframework.stereotype.Service;

import com.example.SCS_MMS.DAO.AssetsDAO;

@Service
public class AssetsService {
    final private AssetsDAO assetsDao;

    public AssetsService(AssetsDAO assetsDao) {
        this.assetsDao = assetsDao;
    }
    
}
