package mypackage.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mypackage.entity.Staff;
import mypackage.exception.ResourceNotFoundException;
import mypackage.repository.StaffRepo;

@Service
public class StaffService {

    @Autowired
    private StaffRepo staffRepo;

    public Staff saveStaff(Staff staff) 
    {
        return staffRepo.save(staff);
    }

    public List<Staff> getAllStaff() 
    {
        return staffRepo.findAll();
    }

    public Staff getStaffById(Long id) 
    {
    	return staffRepo.findById(id)
    	        .orElseThrow(() -> new ResourceNotFoundException("Staff not found with id : " + id));
    }

    public Staff updateStaff(Long id, Staff staff)
    {
        staff.setStaffId(id);
        return staffRepo.save(staff);
    }

    public void deleteStaff(Long id) 
    {
        staffRepo.deleteById(id);
    }
}