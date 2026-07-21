package mypackage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.entity.Doctor;

public interface DoctorRepo extends JpaRepository<Doctor, Long>
{

}
