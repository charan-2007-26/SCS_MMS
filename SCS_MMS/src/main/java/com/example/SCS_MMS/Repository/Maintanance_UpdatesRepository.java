package com.example.SCS_MMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SCS_MMS.Model.Maintanance_UpdatesEntity;

@Repository
public interface Maintanance_UpdatesRepository extends JpaRepository<Maintanance_UpdatesEntity, Long> {
    List<Maintanance_UpdatesEntity> findByRequestRequestId(Long requestId);
}
