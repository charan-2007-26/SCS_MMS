package com.example.SCS_MMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SCS_MMS.Model.UsersEntity;

@Repository
public interface UsersRepository extends JpaRepository<UsersEntity, Long> {
}
