package com.example.SCS_MMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SCS_MMS.Model.UsersEntity;

@Repository
public interface UsersRepository extends JpaRepository<UsersEntity, Long> {
    List<UsersEntity> findByRole(String role);

    List<UsersEntity> findByDepartmentDepartmentId(Long departmentId);
}
