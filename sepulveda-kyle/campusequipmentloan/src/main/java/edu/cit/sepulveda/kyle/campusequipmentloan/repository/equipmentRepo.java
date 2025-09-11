package edu.cit.sepulveda.kyle.campusequipmentloan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.equipmentEntity;

@Repository
public interface equipmentRepo extends JpaRepository<equipmentEntity, Long> {
}
