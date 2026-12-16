package com.example.SCS_MMS.DAO;

import org.springframework.stereotype.Component;

import com.example.SCS_MMS.Repository.Maintanance_UpdatesRepository;

@Component
public class MaintananceDAO {
    final private Maintanance_UpdatesRepository maintanance_Repository;

    public MaintananceDAO(Maintanance_UpdatesRepository maintanance_Repository) {
        this.maintanance_Repository = maintanance_Repository;
    }
    
}
