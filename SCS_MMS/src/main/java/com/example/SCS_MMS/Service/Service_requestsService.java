package com.example.SCS_MMS.Service;

import org.springframework.stereotype.Service;

import com.example.SCS_MMS.DAO.Service_requestDAO;

@Service
public class Service_requestsService {
    final private Service_requestDAO service_requestDAO;

    public Service_requestsService(Service_requestDAO service_requestDAO) {
        this.service_requestDAO = service_requestDAO;
    }

    
    
}
