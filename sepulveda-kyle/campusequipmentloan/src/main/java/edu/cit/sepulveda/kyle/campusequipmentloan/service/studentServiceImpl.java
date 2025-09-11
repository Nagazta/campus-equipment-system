package edu.cit.sepulveda.kyle.campusequipmentloan.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.cit.sepulveda.kyle.campusequipmentloan.repository.studentRepo;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.studentEntity;
@Service
public class studentServiceImpl implements studentService {
    @Autowired
    private studentRepo studentRepo;

    @Override
    public studentEntity saveStudent(studentEntity student){
        return studentRepo.save(student);
    }
}
