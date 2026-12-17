package com.example.SCS_MMS.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SCS_MMS.Model.Service_requestsEntity;
import com.example.SCS_MMS.Service.Service_requestsService;

@RestController
@RequestMapping("/api/requests")
public class Service_requestsController {
    final private Service_requestsService service_requestsService;

    public Service_requestsController(Service_requestsService service_requestsService) {
        this.service_requestsService = service_requestsService;
    }

    @PostMapping
    public ResponseEntity<Service_requestsEntity> create(@RequestBody Service_requestsEntity request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service_requestsService.create(request));
    }

    @GetMapping
    public List<Service_requestsEntity> findAll() {
        return service_requestsService.findAll();
    }

    @GetMapping("/{id}")
    public Service_requestsEntity findById(@PathVariable Long id) {
        return service_requestsService.findById(id);
    }

    @PutMapping("/{id}")
    public Service_requestsEntity update(@PathVariable Long id, @RequestBody Service_requestsEntity request) {
        return service_requestsService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service_requestsService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public List<Service_requestsEntity> findByUser(@PathVariable Long userId) {
        return service_requestsService.findByUserId(userId);
    }

    @GetMapping("/status/{status}")
    public List<Service_requestsEntity> findByStatus(@PathVariable String status) {
        return service_requestsService.findByStatus(status);
    }

    @GetMapping("/priority/{priority}")
    public List<Service_requestsEntity> findByPriority(@PathVariable String priority) {
        return service_requestsService.findByPriority(priority);
    }

    @PutMapping("/{id}/assign/{technicianId}")
    public Service_requestsEntity assignTechnician(
            @PathVariable Long id,
            @PathVariable Long technicianId) {
        return service_requestsService.assignTechnician(id, technicianId);
    }

    @PutMapping("/{id}/status/{status}")
    public Service_requestsEntity updateStatus(
            @PathVariable Long id,
            @PathVariable String status) {
        return service_requestsService.updateStatus(id, status);
    }
}
