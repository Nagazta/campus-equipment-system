package edu.cit.sepulveda.kyle.campusequipmentloan.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import edu.cit.sepulveda.kyle.campusequipmentloan.repository.studentRepo;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.studentEntity;
@Service
public class studentServiceImpl implements studentService {
    @Autowired
    private studentRepo studentRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public studentEntity saveStudent(studentEntity student) {
        student.setPassword(passwordEncoder.encode(student.getPassword()));
        return studentRepo.save(student);
    }
}
