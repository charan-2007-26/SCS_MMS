package com.example.SCS_MMS.Service;

import org.springframework.stereotype.Service;

import com.example.SCS_MMS.DAO.MaintananceDAO;

@Service
public class Maintanance_updatesService {
    final private MaintananceDAO maintananceDao;

    public Maintanance_updatesService(MaintananceDAO maintananceDao) {
        this.maintananceDao = maintananceDao;
    }
    
}
