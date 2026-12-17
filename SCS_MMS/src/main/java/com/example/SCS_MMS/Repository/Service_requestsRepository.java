package com.example.SCS_MMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SCS_MMS.Model.Service_requestsEntity;

@Repository
public interface Service_requestsRepository extends JpaRepository<Service_requestsEntity, Long> {
    List<Service_requestsEntity> findByUserUserId(Long userId);

    List<Service_requestsEntity> findByStatus(String status);

    List<Service_requestsEntity> findByPriority(String priority);
}
