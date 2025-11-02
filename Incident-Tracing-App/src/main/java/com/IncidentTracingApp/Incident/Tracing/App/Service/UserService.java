package com.IncidentTracingApp.Incident.Tracing.App.Service;

import com.IncidentTracingApp.Incident.Tracing.App.Entity.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

    public User createUser(User user);

    public User updatePassword(String password, Long id) throws Exception;

    public User updateUse(User user, Long id) throws Exception;
}
