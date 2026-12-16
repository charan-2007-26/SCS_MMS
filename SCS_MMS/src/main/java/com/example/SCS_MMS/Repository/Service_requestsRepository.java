package com.example.SCS_MMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SCS_MMS.Model.Service_requestsEntity;

@Repository
public interface Service_requestsRepository extends JpaRepository<Service_requestsEntity, Long> {
}
