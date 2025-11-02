package com.IncidentTracingApp.Incident.Tracing.App.Controller;


import com.IncidentTracingApp.Incident.Tracing.App.Entity.Incident;
import com.IncidentTracingApp.Incident.Tracing.App.Service.IncidentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class IncidentController {

    @Autowired
    IncidentServices incidentServices;

    @PostMapping("/incident/{userid}/{adminid}")
    public Incident createInc(@RequestBody Incident incident,@PathVariable Long userid,@PathVariable Long adminid) throws Exception {
        Incident incident1=incidentServices.createIncident(incident,userid,adminid);
        return incident1;
    }

    @GetMapping("/incident")
    public List<Incident> findAllIncident(){
        List<Incident> incident= incidentServices.findAllIncident();
        return incident;
    }

    @PutMapping("/incident/{id}")
    public Incident changeIncident(@PathVariable Long id,@RequestBody Incident incident) throws Exception {
        Incident incident1 = incidentServices.changeIncident(id , incident);
        return incident1;
    }

}
