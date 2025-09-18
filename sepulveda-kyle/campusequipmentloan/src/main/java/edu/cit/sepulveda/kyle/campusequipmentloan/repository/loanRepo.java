package edu.cit.sepulveda.kyle.campusequipmentloan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.loanEntity;

import edu.cit.sepulveda.kyle.campusequipmentloan.entity.studentEntity;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.equipmentEntity;
@Repository
public interface loanRepo extends JpaRepository<loanEntity, Long> {
    int countByStudentAndStatus(studentEntity student, String status);
    boolean existsByStudentAndEquipmentAndStatus(studentEntity student, equipmentEntity equipment, String status);


}
