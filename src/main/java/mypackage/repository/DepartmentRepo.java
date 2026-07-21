package mypackage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.entity.Department;

public interface DepartmentRepo extends JpaRepository<Department, Long>
{

}
