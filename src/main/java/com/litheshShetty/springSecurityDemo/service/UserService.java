package com.litheshShetty.springSecurityDemo.service;

import com.litheshShetty.springSecurityDemo.entity.Users;
import com.litheshShetty.springSecurityDemo.repo.userRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private userRepo repo;

    @Autowired
    AuthenticationManager manager;

    @Autowired
    private JWTService jwtService;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public Users register(Users user){
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

    public List<Users> getAll(){
        return repo.findAll();
    }

    public String verify(Users user) {
        Authentication authentication =
                manager.authenticate(new UsernamePasswordAuthenticationToken
                        (user.getUserName(),user.getPassword()));

        if (authentication.isAuthenticated()){
            return jwtService.generateToken(user.getUserName());
        }

        return "fail";
    }
}
