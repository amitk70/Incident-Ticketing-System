package com.IncidentTracingApp.Incident.Tracing.App.Controller;

import com.IncidentTracingApp.Incident.Tracing.App.Entity.Admin;
import com.IncidentTracingApp.Incident.Tracing.App.Service.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class AdminController {

    @Autowired
    UserController userController;

    @Autowired
    AdminRepository adminRepository;

    @PostMapping("/admin")
    public Admin createAdmin(@RequestBody Admin admin){
        Admin admin1 = adminRepository.save(admin);
        return admin1;
    }

    @GetMapping("/admin")
    public List<Admin> getallAdmin(){
        return adminRepository.findAll();
    }
}
