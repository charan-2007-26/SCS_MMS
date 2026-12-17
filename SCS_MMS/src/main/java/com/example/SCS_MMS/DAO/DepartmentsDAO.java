package com.example.SCS_MMS.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.SCS_MMS.Model.DepartmentsEntity;
import com.example.SCS_MMS.Repository.DepartmentsRepository;

@Component
public class DepartmentsDAO {
    final private DepartmentsRepository deptRepository;

    public DepartmentsDAO(DepartmentsRepository deptRepository) {
        this.deptRepository = deptRepository;
    }

    public DepartmentsEntity save(DepartmentsEntity department) {
        return deptRepository.save(department);
    }

    public List<DepartmentsEntity> findAll() {
        return deptRepository.findAll();
    }

    public Optional<DepartmentsEntity> findById(Long id) {
        return deptRepository.findById(id);
    }

    public void deleteById(Long id) {
        deptRepository.deleteById(id);
    }
}
