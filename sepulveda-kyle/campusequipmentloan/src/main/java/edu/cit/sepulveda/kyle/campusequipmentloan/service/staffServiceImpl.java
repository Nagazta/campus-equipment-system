package edu.cit.sepulveda.kyle.campusequipmentloan.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.cit.sepulveda.kyle.campusequipmentloan.repository.staffRepo;
import edu.cit.sepulveda.kyle.campusequipmentloan.entity.staffEntity;
@Service
public class staffServiceImpl implements staffService {
    @Autowired
    private staffRepo staffRepo;

    @Override
    public staffEntity saveStaff(staffEntity staff){
        return staffRepo.save(staff);
    }
}
