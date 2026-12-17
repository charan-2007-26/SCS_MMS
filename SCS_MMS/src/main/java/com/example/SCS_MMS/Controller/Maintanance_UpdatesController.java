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

import com.example.SCS_MMS.Model.Maintanance_UpdatesEntity;
import com.example.SCS_MMS.Service.Maintanance_updatesService;

@RestController
@RequestMapping("/api/maintenance-updates")
public class Maintanance_UpdatesController {
    final private Maintanance_updatesService MaintananceService;

    public Maintanance_UpdatesController(Maintanance_updatesService maintananceService) {
        MaintananceService = maintananceService;
    }

    @PostMapping
    public ResponseEntity<Maintanance_UpdatesEntity> create(@RequestBody Maintanance_UpdatesEntity update) {
        return ResponseEntity.status(HttpStatus.CREATED).body(MaintananceService.create(update));
    }

    @GetMapping
    public List<Maintanance_UpdatesEntity> findAll() {
        return MaintananceService.findAll();
    }

    @GetMapping("/{id}")
    public Maintanance_UpdatesEntity findById(@PathVariable Long id) {
        return MaintananceService.findById(id);
    }

    @PutMapping("/{id}")
    public Maintanance_UpdatesEntity update(
            @PathVariable Long id,
            @RequestBody Maintanance_UpdatesEntity update) {
        return MaintananceService.update(id, update);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        MaintananceService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/request/{requestId}")
    public List<Maintanance_UpdatesEntity> findByRequest(@PathVariable Long requestId) {
        return MaintananceService.findByRequestId(requestId);
    }
}
