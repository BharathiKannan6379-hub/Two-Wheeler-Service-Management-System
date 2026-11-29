package com.vehicleservice.controller;

import java.io.IOException;


import java.util.List;

import com.vehicleservice.dao.VehicleDAO;
import com.vehicleservice.model.Vehicle;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/viewVehicles")
public class ViewVehicleServlet extends HttpServlet{
	
	@Override 
	protected void doGet(HttpServletRequest req,HttpServletResponse res) 
			throws ServletException,IOException{
		
		VehicleDAO vDAO  = new VehicleDAO();
		
		List<Vehicle> vehicles = vDAO.getAllVehicles();
		
		req.setAttribute("vehicles", vehicles);
		
		req.getRequestDispatcher("/viewVehicles.jsp").forward(req, res);
		
		
	}
}
