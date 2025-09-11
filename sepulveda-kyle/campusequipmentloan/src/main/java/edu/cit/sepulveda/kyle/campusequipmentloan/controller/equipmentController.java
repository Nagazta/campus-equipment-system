package edu.cit.sepulveda.kyle.campusequipmentloan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import edu.cit.sepulveda.kyle.campusequipmentloan.service.equipmentService;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.equipmentEntity;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class    equipmentController {
    @Autowired
    private equipmentService equipmentService;

    @PostMapping("/equipment")
    public String addEquipment(@RequestBody equipmentEntity equipment){
        equipmentService.saveEquipment(equipment);
        return "New Equipment is added";
    }
    @GetMapping("/equipment/available")
    public List<equipmentEntity> getAllEquipment(){
        return equipmentService.getAllEquipment();
    }
}
