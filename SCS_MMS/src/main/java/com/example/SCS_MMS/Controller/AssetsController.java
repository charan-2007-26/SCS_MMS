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

import com.example.SCS_MMS.Model.AssetsEntity;
import com.example.SCS_MMS.Service.AssetsService;

@RestController
@RequestMapping("/api/assets")
public class AssetsController {
    private final AssetsService assetsService;

    public AssetsController(AssetsService assetsService) {
        this.assetsService = assetsService;
    }

    @PostMapping
    public ResponseEntity<AssetsEntity> create(@RequestBody AssetsEntity asset) {
        return ResponseEntity.status(HttpStatus.CREATED).body(assetsService.create(asset));
    }

    @GetMapping
    public List<AssetsEntity> findAll() {
        return assetsService.findAll();
    }

    @GetMapping("/{id}")
    public AssetsEntity findById(@PathVariable Long id) {
        return assetsService.findById(id);
    }

    @PutMapping("/{id}")
    public AssetsEntity update(@PathVariable Long id, @RequestBody AssetsEntity asset) {
        return assetsService.update(id, asset);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        assetsService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/department/{id}")
    public List<AssetsEntity> findByDepartment(@PathVariable Long id) {
        return assetsService.findByDepartmentId(id);
    }

    @GetMapping("/type/{type}")
    public List<AssetsEntity> findByType(@PathVariable String type) {
        return assetsService.findByType(type);
    }

    @GetMapping("/status/{status}")
    public List<AssetsEntity> findByStatus(@PathVariable String status) {
        return assetsService.findByStatus(status);
    }
}

