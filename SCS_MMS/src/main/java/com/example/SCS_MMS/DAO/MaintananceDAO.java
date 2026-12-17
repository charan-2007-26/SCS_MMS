package com.example.SCS_MMS.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.SCS_MMS.Model.Maintanance_UpdatesEntity;
import com.example.SCS_MMS.Repository.Maintanance_UpdatesRepository;

@Component
public class MaintananceDAO {
    final private Maintanance_UpdatesRepository maintanance_Repository;

    public MaintananceDAO(Maintanance_UpdatesRepository maintanance_Repository) {
        this.maintanance_Repository = maintanance_Repository;
    }

    public Maintanance_UpdatesEntity save(Maintanance_UpdatesEntity update) {
        return maintanance_Repository.save(update);
    }

    public List<Maintanance_UpdatesEntity> findAll() {
        return maintanance_Repository.findAll();
    }

    public Optional<Maintanance_UpdatesEntity> findById(Long id) {
        return maintanance_Repository.findById(id);
    }

    public void deleteById(Long id) {
        maintanance_Repository.deleteById(id);
    }

    public List<Maintanance_UpdatesEntity> findByRequestId(Long requestId) {
        return maintanance_Repository.findByRequestRequestId(requestId);
    }
}
