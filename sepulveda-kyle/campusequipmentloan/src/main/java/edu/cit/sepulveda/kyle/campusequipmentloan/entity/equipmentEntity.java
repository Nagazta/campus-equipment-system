package edu.cit.sepulveda.kyle.campusequipmentloan.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Equipment")
public class equipmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long equipment_id;
    private String name;
    private String type;
    private int serialNumber;
    private Boolean availability;

    public equipmentEntity(){

    }
    public Long getEquipment_id(){
        return equipment_id;
    }
    public void setEquipment_id(Long equipment_id){
        this.equipment_id = equipment_id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getType(){
        return type;
    }
    public void setType(String type){
        this.type = type;
    }
    public int getSerialNumber(){
        return serialNumber;
    }
    public void setSerialNumber(int serialNumber){
        this.serialNumber = serialNumber;
    }
    public Boolean getAvailability(){
        return availability;
    }
    public void setAvailability(Boolean availability){
        this.availability = availability;
    }

}
