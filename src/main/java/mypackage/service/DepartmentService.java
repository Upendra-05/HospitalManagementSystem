package mypackage.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mypackage.entity.Department;
import mypackage.exception.ResourceNotFoundException;
import mypackage.repository.DepartmentRepo;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepo departmentRepo;

    public Department saveDepartment(Department department)
    {
        return departmentRepo.save(department);
    }

    public List<Department> getAllDepartments() 
    {
        return departmentRepo.findAll();
    }

    public Department getDepartmentById(Long id) 
    {
    	return departmentRepo.findById(id)
    	        .orElseThrow(() -> new ResourceNotFoundException("Department not found with id : " + id));
    }

    public Department updateDepartment(Long id, Department department) 
    {
        department.setDepartmentId(id);
        return departmentRepo.save(department);
    }

    public void deleteDepartment(Long id) 
    {
        departmentRepo.deleteById(id);
    }
}