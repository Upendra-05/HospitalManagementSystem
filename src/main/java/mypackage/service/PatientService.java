package mypackage.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.entity.Patient;
import mypackage.exception.ResourceNotFoundException;
import mypackage.repository.PatientRepo;

@Service
public class PatientService 
{
	@Autowired
	private PatientRepo patientRepo;
	
	public Patient savePatient(Patient patient)
	{
		return patientRepo.save(patient);
	}
	
	public List<Patient> getAllPatients()
	{
		return patientRepo.findAll();
	}
	
	public Patient getPatientById(Long id)
	{
		return patientRepo.findById(id)
		        .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id : " + id));
	}
	
	public Patient updatePatient(Long id, Patient patient)
	{
		patient.setPatientId(id);
		return patientRepo.save(patient);
	}
	
	public void deletePatient(Long id)
	{
		patientRepo.deleteById(id);
	}
}
