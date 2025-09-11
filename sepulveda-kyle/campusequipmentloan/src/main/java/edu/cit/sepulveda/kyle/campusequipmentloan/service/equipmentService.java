package edu.cit.sepulveda.kyle.campusequipmentloan.service;

import edu.cit.sepulveda.kyle.campusequipmentloan.entity.equipmentEntity;

import java.util.List;

public interface equipmentService {
    public equipmentEntity saveEquipment(equipmentEntity equipment);
    public List<equipmentEntity> getAllEquipment();
    public equipmentEntity getAllEquipmentById(Long id);

}
