package mypackage.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Appointment 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private Long appointmentId;
	private String patientName;
	private String doctorName;
	private String appointmentDate;
	private String appointmentTime;
	private String status;
	
	public Appointment()
	{
		
	}
	public Appointment(Long appointmentId,String patientName,String doctorName,String appointmentDate,String appointmentTime,String status)
	{
		this.appointmentId=appointmentId;
		this.patientName=patientName;
		this.doctorName=doctorName;
		this.appointmentDate=appointmentDate;
		this.appointmentTime=appointmentTime;
		this.status=status;
	}
	public void setAppointmentId(Long appointmentId) {
		this.appointmentId = appointmentId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getAppointmentDate() {
		return appointmentDate;
	}
	public void setAppointmentDate(String appointmentDate) {
		this.appointmentDate = appointmentDate;
	}
	public String getAppointmentTime() {
		return appointmentTime;
	}
	public void setAppointmentTime(String appointmentTime) {
		this.appointmentTime = appointmentTime;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
}
