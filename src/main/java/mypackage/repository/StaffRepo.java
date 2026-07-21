package mypackage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.entity.Staff;

public interface StaffRepo extends JpaRepository<Staff, Long> 
{

}
