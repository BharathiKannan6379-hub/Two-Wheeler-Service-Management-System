package com.vehicleservice.model;

public class Vehicle{
	
	private String vehicleNo;
	private String ownerName;
	private String mobile;
	private String model;
	
	public Vehicle(){
		
	}
	
	public Vehicle(String vehicleNo,String ownerName,String mobile,String model) {
		
		this.vehicleNo = vehicleNo;
		this.ownerName = ownerName;
		this.mobile = mobile;
		this.model = model;
		
		
	}
	
	public String getVehicleNo() {
		
		return vehicleNo;
	}
	
	public void setVehicleNo(String vehicleNo) {
			this.vehicleNo = vehicleNo;
	}
	
	public String getOwnerName() {
		return ownerName;
	}
	
	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName; 
		
	}
	
	public String getMobile() {
		 return mobile;
	 }

	public void setMobile(String mobile) {
       this.mobile = mobile;
	  }

	public String getModel() {
	    return model;
	  }

	public void setModel(String model) {
	    this.model = model;
	  }
	
	
}