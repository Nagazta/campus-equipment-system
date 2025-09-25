package edu.cit.sepulveda.kyle.campusequipmentloan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import edu.cit.sepulveda.kyle.campusequipmentloan.service.staffService;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.staffEntity;
@RestController
@RequestMapping("/api")
@CrossOrigin
public class staffController {
    @Autowired
    private staffService staffService;

    @PostMapping("/staff/add")
    public String addStaff(@RequestBody staffEntity staff){
        staffService.saveStaff(staff);
        return "New Staff record is added";
    }
}
