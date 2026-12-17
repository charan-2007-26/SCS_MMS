package com.example.SCS_MMS.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.SCS_MMS.DAO.Service_requestDAO;
import com.example.SCS_MMS.DAO.UsersDAO;
import com.example.SCS_MMS.Model.Service_requestsEntity;

@Service
@Transactional(readOnly = true)
public class Service_requestsService {
    final private Service_requestDAO service_requestDAO;
    final private UsersDAO usersDAO;

    public Service_requestsService(Service_requestDAO service_requestDAO, UsersDAO usersDAO) {
        this.service_requestDAO = service_requestDAO;
        this.usersDAO = usersDAO;
    }

    @Transactional
    public Service_requestsEntity create(Service_requestsEntity request) {
        request.setRequestId(null);
        if (request.getCreatedAt() == null) {
            request.setCreatedAt(LocalDateTime.now());
        }
        return service_requestDAO.save(request);
    }

    public List<Service_requestsEntity> findAll() {
        return service_requestDAO.findAll();
    }

    public Service_requestsEntity findById(Long id) {
        return service_requestDAO.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Service request not found"));
    }

    @Transactional
    public Service_requestsEntity update(Long id, Service_requestsEntity request) {
        Service_requestsEntity existing = findById(id);
        request.setRequestId(id);
        if (request.getCreatedAt() == null) {
            request.setCreatedAt(existing.getCreatedAt());
        }
        return service_requestDAO.save(request);
    }

    @Transactional
    public void delete(Long id) {
        findById(id);
        service_requestDAO.deleteById(id);
    }

    public List<Service_requestsEntity> findByUserId(Long userId) {
        return service_requestDAO.findByUserId(userId);
    }

    public List<Service_requestsEntity> findByStatus(String status) {
        return service_requestDAO.findByStatus(status);
    }

    public List<Service_requestsEntity> findByPriority(String priority) {
        return service_requestDAO.findByPriority(priority);
    }

    @Transactional
    public Service_requestsEntity assignTechnician(Long requestId, Long technicianId) {
        Service_requestsEntity request = findById(requestId);
        request.setTechnician(usersDAO.findById(technicianId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Technician not found")));
        return service_requestDAO.save(request);
    }

    @Transactional
    public Service_requestsEntity updateStatus(Long requestId, String status) {
        Service_requestsEntity request = findById(requestId);
        request.setStatus(status);
        return service_requestDAO.save(request);
    }
}
