package mypackage.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Prescription 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private Long prescriptionId;
	private String patientName;
	private String doctorName;
	private String medicine;
	private String dosage;
	private String remarks;
	
	public Prescription()
	{
		
	}
	public Prescription(Long prescriptionId,String patientName,String doctorName,String medicine,String dosage,String remarks)
	{
		this.prescriptionId=prescriptionId;
		this.patientName=patientName;
		this.doctorName=doctorName;
		this.medicine=medicine;
		this.dosage=dosage;
		this.remarks=remarks;
	}
	public Long getPrescriptionId() {
		return prescriptionId;
	}
	public void setPrescriptionId(Long prescriptionId) {
		this.prescriptionId = prescriptionId;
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
	public String getMedicine() {
		return medicine;
	}
	public void setMedicine(String medicine) {
		this.medicine = medicine;
	}
	public String getDosage() {
		return dosage;
	}
	public void setDosage(String dosage) {
		this.dosage = dosage;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
}
