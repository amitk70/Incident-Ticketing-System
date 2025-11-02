package com.IncidentTracingApp.Incident.Tracing.App.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;


@Entity
@Table
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String incidentname;
    private String incidentpriority;
    private LocalDateTime cratedAt;
    private String description;
    @ManyToOne
    private Admin admin;
    private String status;
    @ManyToOne
    private User user;

    public Incident(){

    }

    public Incident(Long id, String incidentname, String incidentpriority, LocalDateTime cratedAt, String description, Admin admin, String status, User user) {
        super();
        this.id = id;
        this.incidentname = incidentname;
        this.incidentpriority = incidentpriority;
        this.cratedAt = cratedAt;
        this.description = description;
        this.admin = admin;
        this.status = status;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIncidentname() {
        return incidentname;
    }

    public void setIncidentname(String incidentname) {
        this.incidentname = incidentname;
    }

    public String getIncidentpriority() {
        return incidentpriority;
    }

    public void setIncidentpriority(String incidentpriority) {
        this.incidentpriority = incidentpriority;
    }

    public LocalDateTime getCratedAt() {
        return cratedAt;
    }

    public void setCratedAt(LocalDateTime cratedAt) {
        this.cratedAt = cratedAt;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
