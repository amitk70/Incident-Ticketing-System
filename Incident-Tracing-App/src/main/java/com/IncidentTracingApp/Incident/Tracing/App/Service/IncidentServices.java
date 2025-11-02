package com.IncidentTracingApp.Incident.Tracing.App.Service;


import com.IncidentTracingApp.Incident.Tracing.App.Entity.Incident;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IncidentServices {

    public Incident createIncident(Incident incident, Long userid, Long adminid) throws Exception;


    public List<Incident> findAllIncident();

    public Incident changeIncident(Long id,Incident incident) throws Exception;
}
