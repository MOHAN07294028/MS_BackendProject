package com.techwidhm.springBootApi.controller;

import com.techwidhm.springBootApi.entity.User;
import com.techwidhm.springBootApi.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserService service;

    // CREATE
    @PostMapping
    public User create(@RequestBody User user) {
        return service.save(user);
    }

    // READ ALL
    @GetMapping
    public List<User> getAll() {
        return service.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return service.findById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        return service.save(user);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted successfully";
    }
}
