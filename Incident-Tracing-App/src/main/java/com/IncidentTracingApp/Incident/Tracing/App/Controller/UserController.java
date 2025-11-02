package com.IncidentTracingApp.Incident.Tracing.App.Controller;


import com.IncidentTracingApp.Incident.Tracing.App.Entity.User;
import com.IncidentTracingApp.Incident.Tracing.App.Repository.UserRepository;
import com.IncidentTracingApp.Incident.Tracing.App.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    UserRepository userRepository;

    @GetMapping("/user")
    public List<User> getAllUser() {
        List<User> users = userRepository.findAll();
        return users;
    }

    @PostMapping("/user")
    public User createUser(@RequestBody User user){
        User createduser=userService.createUser(user);
        return createduser;
    }
}
