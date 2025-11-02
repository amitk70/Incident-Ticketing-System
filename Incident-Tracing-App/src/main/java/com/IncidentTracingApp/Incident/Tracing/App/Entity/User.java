package com.IncidentTracingApp.Incident.Tracing.App.Entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String username;
    private String password;
    private String name;
    private String mobile;
    @ManyToOne
    private Incident tickets;

    public User(){

    }

    public User(Long id, String username, String password, String name, String mobile, Incident tickets) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
        this.mobile = mobile;
        this.tickets = tickets;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public Incident getTickets() {
        return tickets;
    }

    public void setTickets(Incident tickets) {
        this.tickets = tickets;
    }
}
