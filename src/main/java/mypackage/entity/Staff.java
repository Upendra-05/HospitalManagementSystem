package mypackage.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Staff 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private Long staffId;
	private String staffName;
	private String designation;
	private double salary;
	private String shift;
	private String phone;
	
	public Staff()
	{
		
	}
	public Staff(Long staffId,String staffName,String designation,double salary,String shift,String phone)
	{
		this.staffId=staffId;
		this.staffName=staffName;
		this.designation=designation;
		this.salary=salary;
		this.shift=shift;
		this.phone=phone;
	}
	public Long getStaffId() {
		return staffId;
	}
	public void setStaffId(Long staffId) {
		this.staffId = staffId;
	}
	public String getStaffName() {
		return staffName;
	}
	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
}
