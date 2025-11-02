package com.IncidentTracingApp.Incident.Tracing.App.ServiceImpl;

import com.IncidentTracingApp.Incident.Tracing.App.Entity.User;
import com.IncidentTracingApp.Incident.Tracing.App.Repository.UserRepository;
import com.IncidentTracingApp.Incident.Tracing.App.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User updatePassword(String password, Long id) throws Exception {
        Optional<User> user= userRepository.findById(id);
        if (user.isEmpty()){
            throw new Exception("User Not Available");
        }
        User olduser = user.get();
        olduser.setPassword(password);
        userRepository.save(olduser);
        return olduser;
    }

    @Override
    public User updateUse(User user, Long id) throws Exception {
        Optional<User> user1= userRepository.findById(id);
        if (user1.isEmpty()){
            throw new Exception("User Not Available");
        }
        User olduser= user1.get();
        olduser.setName(user.getName());
        olduser.setMobile(user.getMobile());
        userRepository.save(olduser);
        return olduser;
    }
}
