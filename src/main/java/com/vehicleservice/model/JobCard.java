package com.vehicleservice.model;

import java.math.BigDecimal;

import java.util.Date;


public class JobCard{
	
	private String jobNo;
	private String vehicleNo;
	private Date inDate;
	private String complaint;
	private String status;
	private BigDecimal amount;
	
	
	public JobCard() {
		
	}
	
	public JobCard(String jobNo,String vehicleNo,Date inDate,
			String complaint,String status,BigDecimal amount) {
		
		this.jobNo = jobNo;
		this.vehicleNo = vehicleNo;
		this.inDate = inDate;
		this.complaint = complaint;
		this.status = status;
		this.amount = amount;
		
	}
	
	
	 public String getJobNo() {
	        return jobNo;
	 }

	 public void setJobNo(String jobNo) {
	        this.jobNo = jobNo;
	    }

	 public String getVehicleNo() {
	        return vehicleNo;
	    }

	 public void setVehicleNo(String vehicleNo) {
	        this.vehicleNo = vehicleNo;
	    }

	 public Date getInDate() {
	        return inDate;
	    }

	 public void setInDate(Date inDate) {
	        this.inDate = inDate;
	    }

	 public String getComplaint() {
	        return complaint;
	    }

	 public void setComplaint(String complaint) {
	        this.complaint = complaint;
	    }

	 public String getStatus() {
	        return status;
	    }

	 public void setStatus(String status) {
	        this.status = status;
	    }
	 
	 public BigDecimal getAmount() {
	        return amount;
	    }

	 public void setAmount(BigDecimal amount) {
	        this.amount = amount;
	    }
}