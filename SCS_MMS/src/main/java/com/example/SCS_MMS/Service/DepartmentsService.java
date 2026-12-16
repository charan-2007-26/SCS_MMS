package com.example.SCS_MMS.Service;

import org.springframework.stereotype.Service;

import com.example.SCS_MMS.DAO.DepartmentsDAO;

@Service
public class DepartmentsService {
    final private DepartmentsDAO deptDao;

    public DepartmentsService(DepartmentsDAO deptDao) {
        this.deptDao = deptDao;
    }

}
