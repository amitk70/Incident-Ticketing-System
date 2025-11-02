package com.IncidentTracingApp.Incident.Tracing.App.ServiceImpl;

import com.IncidentTracingApp.Incident.Tracing.App.Entity.Admin;
import com.IncidentTracingApp.Incident.Tracing.App.Entity.Incident;
import com.IncidentTracingApp.Incident.Tracing.App.Entity.User;
import com.IncidentTracingApp.Incident.Tracing.App.Repository.IncidentRepository;
import com.IncidentTracingApp.Incident.Tracing.App.Repository.UserRepository;
import com.IncidentTracingApp.Incident.Tracing.App.Service.AdminRepository;
import com.IncidentTracingApp.Incident.Tracing.App.Service.IncidentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class IncidentServiceImp implements IncidentServices {

    @Autowired
    IncidentRepository incidentRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    AdminRepository adminRepository;

    @Override
    public Incident createIncident(Incident incident, Long userid, Long adminid) throws Exception {
        User user = userRepository.findById(userid).get();
        Admin admin = adminRepository.findById(adminid).get();

        Incident incident1 = new Incident();
        incident1.setIncidentname(incident.getIncidentname());
        incident1.setCratedAt(LocalDateTime.now());
        incident1.setAdmin(admin);
        incident1.setIncidentpriority(incident.getIncidentpriority());
        incident1.setDescription(incident.getDescription());
        incident1.setStatus(incident.getStatus());
        user.setTickets(incident1);
        incident1.setUser(user);
        incidentRepository.save(incident1);
        userRepository.save(user);
        return incident1;
    }

    @Override
    public List<Incident> findAllIncident() {
        List<Incident> incident=incidentRepository.findAll();
        return incident;
    }

    @Override
    public Incident changeIncident(Long id, Incident incident) throws Exception{
        Optional<Incident> incident1 = incidentRepository.findById(id);
        if(incident1.isEmpty()){
            throw new Exception("Incident not found"+id);
        }
        Incident oldInc = incident1.get();


        oldInc.setIncidentname(incident.getIncidentname());
        oldInc.setCratedAt(LocalDateTime.now());
//        oldInc.setAssignedTo(incident.getAssignedTo());
        oldInc.setIncidentpriority(incident.getIncidentpriority());
        oldInc.setDescription(incident.getDescription());
        oldInc.setStatus(incident.getStatus());
        incidentRepository.save(oldInc);
        return oldInc;
    }


}
