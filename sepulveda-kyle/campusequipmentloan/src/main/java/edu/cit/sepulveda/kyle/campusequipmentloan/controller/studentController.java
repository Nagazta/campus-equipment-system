package edu.cit.sepulveda.kyle.campusequipmentloan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import edu.cit.sepulveda.kyle.campusequipmentloan.service.studentService;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.studentEntity;
@RestController
@RequestMapping("/api")
@CrossOrigin
public class studentController {
    @Autowired
    private studentService studentService;

    @PostMapping("/student/add")
    public String addStudent(@RequestBody studentEntity student){
        studentService.saveStudent(student);
        return "New Student record is added";
    }

}
