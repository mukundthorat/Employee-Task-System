package com.company.employee_task_system.configs;

import com.company.employee_task_system.entity.User;
import com.company.employee_task_system.enums.Role;
import com.company.employee_task_system.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdmin(
            UserRepository userRepo,
            BCryptPasswordEncoder encoder
    ){
      return args -> {
          if(userRepo.findByEmail("admin@company.com").isEmpty()){
              User admin=new User();
              admin.setName("System Admin");
              admin.setEmail("admin@company.com");
              admin.setRole(Role.ADMIN);
              admin.setActive(true);
              admin.setPassword(encoder.encode("admin123"));

              userRepo.save(admin);
              System.out.println("Default ADMIN created");
          }
      };
    };
}
