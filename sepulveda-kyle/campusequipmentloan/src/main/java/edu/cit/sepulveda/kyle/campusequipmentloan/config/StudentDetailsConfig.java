package edu.cit.sepulveda.kyle.campusequipmentloan.config;

import edu.cit.sepulveda.kyle.campusequipmentloan.entity.studentEntity;
import edu.cit.sepulveda.kyle.campusequipmentloan.repository.studentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class StudentDetailsConfig {

    @Autowired
    private studentRepo studentRepo;

    @Bean
    public UserDetailsService userDetailsService() {
        return email -> {
            studentEntity student = studentRepo.findByEmail(email);
            if (student == null) {
                throw new UsernameNotFoundException("Student not found: " + email);
            }
            return User.withUsername(student.getEmail())
                    .password(student.getPassword())
                    .roles("STUDENT")
                    .build();
        };
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // password hashing
    }
}
