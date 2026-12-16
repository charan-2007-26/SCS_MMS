package com.example.SCS_MMS.DAO;

import org.springframework.stereotype.Component;

import com.example.SCS_MMS.Repository.DepartmentsRepository;

@Component
public class DepartmentsDAO {
    final private DepartmentsRepository deptRepository;

    public DepartmentsDAO(DepartmentsRepository deptRepository) {
        this.deptRepository = deptRepository;
    }
    
    
}
