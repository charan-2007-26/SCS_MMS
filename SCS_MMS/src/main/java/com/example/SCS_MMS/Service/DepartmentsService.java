package com.example.SCS_MMS.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.SCS_MMS.DAO.DepartmentsDAO;
import com.example.SCS_MMS.Model.DepartmentsEntity;

@Service
@Transactional(readOnly = true)
public class DepartmentsService {
    final private DepartmentsDAO deptDao;

    public DepartmentsService(DepartmentsDAO deptDao) {
        this.deptDao = deptDao;
    }

    @Transactional
    public DepartmentsEntity create(DepartmentsEntity department) {
        department.setDepartmentId(null);
        return deptDao.save(department);
    }

    public List<DepartmentsEntity> findAll() {
        return deptDao.findAll();
    }

    public DepartmentsEntity findById(Long id) {
        return deptDao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found"));
    }

    @Transactional
    public DepartmentsEntity update(Long id, DepartmentsEntity department) {
        findById(id);
        department.setDepartmentId(id);
        return deptDao.save(department);
    }

    @Transactional
    public void delete(Long id) {
        findById(id);
        deptDao.deleteById(id);
    }
}
