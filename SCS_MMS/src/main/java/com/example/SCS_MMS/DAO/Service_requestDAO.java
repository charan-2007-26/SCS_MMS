package com.example.SCS_MMS.DAO;

import org.springframework.stereotype.Component;

import com.example.SCS_MMS.Repository.Service_requestsRepository;

@Component
public class Service_requestDAO {
    final private Service_requestsRepository serviceRepository;

    public Service_requestDAO(Service_requestsRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }
    
}
