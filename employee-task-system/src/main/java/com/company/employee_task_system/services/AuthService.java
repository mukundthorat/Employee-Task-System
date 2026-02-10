package com.company.employee_task_system.services;

import com.company.employee_task_system.dto.LoginRequest;
import com.company.employee_task_system.dto.LoginResponse;
import com.company.employee_task_system.dto.RegisterRequest;
import com.company.employee_task_system.entity.User;
import com.company.employee_task_system.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepo;
    private final BCryptPasswordEncoder encoder;

    public AuthService(UserRepository userRepo, BCryptPasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    //register
    public void register(RegisterRequest request){
        User user=new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        //the password is encoded here
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        userRepo.save(user);
    }

    //login
    public LoginResponse login(LoginRequest request){
        //chks if email id exists in db
        User user=userRepo.findByEmail(request.getEmail())
                .orElseThrow(()-> new RuntimeException("Invalid Email"));

        //encoder matches a method that
        // mathches the given password after hashing to user password password that is already hashed
        //for passwoed matching
        if(!encoder.matches(request.getPassword(),user.getPassword())){
            throw new RuntimeException("Invalid password.");
        }

        return new LoginResponse(
                user.getId(),
                user.getName(),
                user.getRole(),
                user.getEmail()
        );
    }

}
