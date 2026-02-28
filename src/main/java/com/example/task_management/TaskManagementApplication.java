package com.example.task_management;

import com.example.task_management.entities.User;
import com.example.task_management.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TaskManagementApplication {

    public static void main(String[] args) {SpringApplication.run(TaskManagementApplication.class, args);}

    /*@Bean
    CommandLineRunner initDB(UserRepository userRepository)
    {
        return args -> {
            *//*User user = new User();
            user.setFirstName("Lamine");
            user.setLastName("NDIAYE");
            user.setEmail("lamine@gmail.com");
            user.setPhone("+221781389700");*//*

            userRepository.save(
                    User.builder()
                            .firstName("Fatou")
                            .lastName("DIOP")
                            .email("fatou@gmail.com")
                            .build()
            );
        };
    }*/
}
