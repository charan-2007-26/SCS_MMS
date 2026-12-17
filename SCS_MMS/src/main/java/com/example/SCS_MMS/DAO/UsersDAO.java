package com.example.SCS_MMS.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.SCS_MMS.Model.UsersEntity;
import com.example.SCS_MMS.Repository.UsersRepository;

@Component
public class UsersDAO {
    final private UsersRepository userRepository;

    public UsersDAO(UsersRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UsersEntity save(UsersEntity user) {
        return userRepository.save(user);
    }

    public List<UsersEntity> findAll() {
        return userRepository.findAll();
    }

    public Optional<UsersEntity> findById(Long id) {
        return userRepository.findById(id);
    }

    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }

    public List<UsersEntity> findByRole(String role) {
        return userRepository.findByRole(role);
    }

    public List<UsersEntity> findByDepartmentId(Long departmentId) {
        return userRepository.findByDepartmentDepartmentId(departmentId);
    }
}
