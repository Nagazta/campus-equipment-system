package edu.cit.sepulveda.kyle.campusequipmentloan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.cit.sepulveda.kyle.campusequipmentloan.entity.staffEntity;
public interface staffRepo extends JpaRepository<staffEntity, Long> {
}
