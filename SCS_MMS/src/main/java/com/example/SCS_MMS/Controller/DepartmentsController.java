package com.example.SCS_MMS.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.SCS_MMS.Service.DepartmentsService;

@RestController
public class DepartmentsController {
    final private DepartmentsService deptService;

    public DepartmentsController(DepartmentsService deptService) {
        this.deptService = deptService;
    }
    
}
