package edu.cit.sepulveda.kyle.campusequipmentloan.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import edu.cit.sepulveda.kyle.campusequipmentloan.repository.equipmentRepo;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.equipmentEntity;

import java.util.List;

@Service
public class equipmentServiceImpl implements equipmentService{
    @Autowired
    private  equipmentRepo equipmentRepo;

    @Override
    public equipmentEntity saveEquipment(equipmentEntity equipment){

        return equipmentRepo.save(equipment);
    }
    @Override
    public List<equipmentEntity> getAllEquipment(){

        return equipmentRepo.findAll();
    }
    @Override
    public equipmentEntity getAllEquipmentById(Long id){
        return  equipmentRepo.findById(id).orElse(null);
    }

}
