package com.IncidentTracingApp.Incident.Tracing.App.Service;

import com.IncidentTracingApp.Incident.Tracing.App.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
}
