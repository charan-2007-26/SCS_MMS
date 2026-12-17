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

import com.example.SCS_MMS.Model.DepartmentsEntity;
import com.example.SCS_MMS.Service.DepartmentsService;

@RestController
@RequestMapping("/api/departments")
public class DepartmentsController {
    final private DepartmentsService deptService;

    public DepartmentsController(DepartmentsService deptService) {
        this.deptService = deptService;
    }

    @PostMapping
    public ResponseEntity<DepartmentsEntity> create(@RequestBody DepartmentsEntity department) {
        return ResponseEntity.status(HttpStatus.CREATED).body(deptService.create(department));
    }

    @GetMapping
    public List<DepartmentsEntity> findAll() {
        return deptService.findAll();
    }

    @GetMapping("/{id}")
    public DepartmentsEntity findById(@PathVariable Long id) {
        return deptService.findById(id);
    }

    @PutMapping("/{id}")
    public DepartmentsEntity update(@PathVariable Long id, @RequestBody DepartmentsEntity department) {
        return deptService.update(id, department);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deptService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
