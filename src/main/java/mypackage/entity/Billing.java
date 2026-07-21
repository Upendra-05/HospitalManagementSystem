package mypackage.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Billing 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private Long billingId;
	private String patientName;
	private double doctorFee;
	private double medicineFee;
	private double roomCharge;
	private double totalAmount;
	private String paymentStatus;
	
	public Billing()
	{
		
	}
	public Billing(Long billingId,String patientName,double doctorFee,double medicineFee,double roomCharge,double totalAmount,String paymentStatus)
	{
		this.billingId=billingId;
		this.patientName=patientName;
		this.doctorFee=doctorFee;
		this.medicineFee=medicineFee;
		this.roomCharge=roomCharge;
		this.totalAmount=totalAmount;
		this.paymentStatus=paymentStatus;
	}
	public Long getBillingId() {
		return billingId;
	}
	public void setBillingId(Long billingId) {
		this.billingId = billingId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public double getDoctorFee() {
		return doctorFee;
	}
	public void setDoctorFee(double doctorFee) {
		this.doctorFee = doctorFee;
	}
	public double getMedicineFee() {
		return medicineFee;
	}
	public void setMedicineFee(double medicineFee) {
		this.medicineFee = medicineFee;
	}
	public double getRoomCharge() {
		return roomCharge;
	}
	public void setRoomCharge(double roomCharge) {
		this.roomCharge = roomCharge;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
}
