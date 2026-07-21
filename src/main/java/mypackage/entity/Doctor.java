package mypackage.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Doctor 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private Long doctorId;
	private String doctorName;
	private String specialization;
	private int experience;
	private String phone;
	private String email;
	private String department;
	
	public Doctor()
	{
		
	}
	public Doctor(Long doctorId,String doctorName,String specialization, int experience,String phone,String email,String department)
	{
		this.doctorId=doctorId;
		this.doctorName=doctorName;
		this.specialization=specialization;
		this.experience=experience;
		this.phone=phone;
		this.email=email;
		this.department=department;
	}
	public Long getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(Long doctorId) {
		this.doctorId = doctorId;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getSpecialization() {
		return specialization;
	}
	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
}
