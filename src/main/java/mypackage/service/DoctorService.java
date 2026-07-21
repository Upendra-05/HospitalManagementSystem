package mypackage.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.entity.Doctor;
import mypackage.exception.ResourceNotFoundException;
import mypackage.repository.DoctorRepo;

@Service
public class DoctorService 
{
	@Autowired
	private DoctorRepo doctorRepo;
	
	public Doctor saveDoctor(Doctor doctor)
	{
		return doctorRepo.save(doctor);
	}
	
	public List<Doctor> getAllDoctors()
	{
		return doctorRepo.findAll();				
	}
	
	public Doctor getDoctorById(Long id)
	{
		return doctorRepo.findById(id)
		        .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id : " + id));
	}
	
	public Doctor updateDoctor(Long id, Doctor doctor)
	{
		doctor.setDoctorId(id);
		return doctorRepo.save(doctor);
	}
	
	public void deleteDoctor(Long id)
	{
		doctorRepo.deleteById(id);
	}
}
