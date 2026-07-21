package mypackage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.entity.Prescription;

public interface PrescriptionRepo extends JpaRepository<Prescription, Long> 
{

}
