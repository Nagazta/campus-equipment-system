package edu.cit.sepulveda.kyle.campusequipmentloan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.cit.sepulveda.kyle.campusequipmentloan.entity.studentEntity;
@Repository
public interface studentRepo extends JpaRepository<studentEntity, Long> {
    studentEntity findByEmail(String email);
}
