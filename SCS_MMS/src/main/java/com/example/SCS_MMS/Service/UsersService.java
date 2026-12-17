package com.example.SCS_MMS.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.SCS_MMS.DAO.UsersDAO;
import com.example.SCS_MMS.Model.UsersEntity;

@Service
@Transactional(readOnly = true)
public class UsersService {
    final private UsersDAO usersDao;

    public UsersService(UsersDAO usersDao) {
        this.usersDao = usersDao;
    }

    @Transactional
    public UsersEntity create(UsersEntity user) {
        user.setUserId(null);
        return usersDao.save(user);
    }

    public List<UsersEntity> findAll() {
        return usersDao.findAll();
    }

    public UsersEntity findById(Long id) {
        return usersDao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    @Transactional
    public UsersEntity update(Long id, UsersEntity user) {
        findById(id);
        user.setUserId(id);
        return usersDao.save(user);
    }

    @Transactional
    public void delete(Long id) {
        findById(id);
        usersDao.deleteById(id);
    }

    public List<UsersEntity> findByRole(String role) {
        return usersDao.findByRole(role);
    }

    public List<UsersEntity> findByDepartmentId(Long departmentId) {
        return usersDao.findByDepartmentId(departmentId);
    }
}
