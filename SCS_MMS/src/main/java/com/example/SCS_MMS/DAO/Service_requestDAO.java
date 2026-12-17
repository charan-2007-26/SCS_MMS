package com.example.SCS_MMS.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.SCS_MMS.Model.Service_requestsEntity;
import com.example.SCS_MMS.Repository.Service_requestsRepository;

@Component
public class Service_requestDAO {
    final private Service_requestsRepository serviceRepository;

    public Service_requestDAO(Service_requestsRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public Service_requestsEntity save(Service_requestsEntity request) {
        return serviceRepository.save(request);
    }

    public List<Service_requestsEntity> findAll() {
        return serviceRepository.findAll();
    }

    public Optional<Service_requestsEntity> findById(Long id) {
        return serviceRepository.findById(id);
    }

    public void deleteById(Long id) {
        serviceRepository.deleteById(id);
    }

    public List<Service_requestsEntity> findByUserId(Long userId) {
        return serviceRepository.findByUserUserId(userId);
    }

    public List<Service_requestsEntity> findByStatus(String status) {
        return serviceRepository.findByStatus(status);
    }

    public List<Service_requestsEntity> findByPriority(String priority) {
        return serviceRepository.findByPriority(priority);
    }
}
