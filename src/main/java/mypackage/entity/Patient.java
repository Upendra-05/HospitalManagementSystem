package mypackage.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Patient 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private Long patientId;
	private String patientName;
	private int age;
	private String gender;
	private String phone;
	private String address;
	private String bloodGroup;
	private String disease;
	
	public Patient()
	{
		
	}
	public Patient(Long patientId,String patientName,int age,String gender,String phone,String address,String bloodGroup,String disease)
	{
		this.patientId=patientId;
		this.patientName=patientName;
		this.age=age;
		this.gender=gender;
		this.phone=phone;
		this.address=address;
		this.bloodGroup=bloodGroup;
		this.disease=disease;
	}
	
	public Long getPatientId() {
		return patientId;
	}
	public void setPatientId(Long patientId) {
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getBloodGroup() {
		return bloodGroup;
	}
	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}
	public String getDisease() {
		return disease;
	}
	public void setDisease(String disease) {
		this.disease = disease;
	}
}