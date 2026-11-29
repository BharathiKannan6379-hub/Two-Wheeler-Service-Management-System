package com.vehicleservice.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;



import com.vehicleservice.model.Vehicle;
import com.vehicleservice.util.DBConnection;

public class VehicleDAO{
	
	public boolean addVehicle(Vehicle vehicle) {
		
			String sql = "insert into vehicles (vehicle_no,owner_name,mobile,model) values (?,?,?,?)";
			
			
			try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
				
				ps.setString(1, vehicle.getVehicleNo());
				ps.setString(2,vehicle.getOwnerName());
				ps.setString(3,vehicle.getMobile());
				ps.setString(4, vehicle.getModel());
				
				int rows = ps.executeUpdate();
				
				return rows>0;
				
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
			
			return false;
	}
	
	
	public boolean isVehicleExists(String vehicleNo) {

	    String sql = "select 1 from vehicles where vehicle_no = ?";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, vehicleNo);

	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next();
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	
	public boolean isMobileExists(String mobile) {
	    String sql = "SELECT 1 FROM vehicles WHERE mobile = ?";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, mobile);
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next(); 
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}
	
	
	public List<Vehicle> getAllVehicles(){
		
		List<Vehicle> vehicles = new ArrayList<>();
		
		String sql = "select * from vehicles";
		
		try(Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery()){
			
			while(rs.next()) {
				
				
				Vehicle vehicle = new Vehicle();
				
				vehicle.setVehicleNo(rs.getString("vehicle_no"));
				vehicle.setOwnerName(rs.getString("owner_name"));
				vehicle.setMobile(rs.getString("mobile"));
				vehicle.setModel(rs.getString("model"));
				
				vehicles.add(vehicle);
				
				
			}
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return vehicles;
				
	}
}