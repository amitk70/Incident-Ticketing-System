package com.IncidentTracingApp.Incident.Tracing.App.Repository;

import com.IncidentTracingApp.Incident.Tracing.App.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
