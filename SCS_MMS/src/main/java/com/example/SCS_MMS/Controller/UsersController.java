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

import com.example.SCS_MMS.Model.UsersEntity;
import com.example.SCS_MMS.Service.UsersService;

@RestController
@RequestMapping("/api/users")
public class UsersController {
    final private UsersService userService;

    public UsersController(UsersService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UsersEntity> create(@RequestBody UsersEntity user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(user));
    }

    @GetMapping
    public List<UsersEntity> findAll() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public UsersEntity findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @PutMapping("/{id}")
    public UsersEntity update(@PathVariable Long id, @RequestBody UsersEntity user) {
        return userService.update(id, user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/role/{role}")
    public List<UsersEntity> findByRole(@PathVariable String role) {
        return userService.findByRole(role);
    }

    @GetMapping("/department/{id}")
    public List<UsersEntity> findByDepartment(@PathVariable Long id) {
        return userService.findByDepartmentId(id);
    }
}
