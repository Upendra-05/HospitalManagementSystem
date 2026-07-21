package mypackage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.entity.Patient;

public interface PatientRepo extends JpaRepository<Patient, Long>
{

}
