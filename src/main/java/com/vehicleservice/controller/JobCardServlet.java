package com.vehicleservice.controller;

import java.io.IOException;


import java.util.Date;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.vehicleservice.dao.JobCardDAO;
import com.vehicleservice.dao.VehicleDAO;
import com.vehicleservice.model.JobCard;
import com.vehicleservice.model.Vehicle;


@WebServlet("/addJobCard")
public class  JobCardServlet extends HttpServlet{
	
	private JobCardDAO jcDAO;
	private VehicleDAO vDAO;
	
	
	@Override 
	public void init() {
			jcDAO = new JobCardDAO();
			vDAO = new VehicleDAO();
	}
	
	
	@Override
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
		
		String nextJobNo = jcDAO.generateNextJobNo();
		List<Vehicle> vehicles = vDAO.getAllVehicles();
		String todayDate = LocalDate.now().toString();
		
		req.setAttribute("nextJobNo", nextJobNo);
		req.setAttribute("vehicles", vehicles);
		req.setAttribute("todayDate", todayDate);
		
		req.getRequestDispatcher("/addJobCard.jsp").forward(req, res);
		
	}
	
	@Override
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
		
		 HttpSession session = req.getSession(); 
		
			String vehicleNo = req.getParameter("vehicleNo");
			String inDateStr = req.getParameter("inDate");
			String complaint = req.getParameter("complaint");
			String amountValue = req.getParameter("amount");
			
			
			if(vehicleNo != null) {
				
				vehicleNo = vehicleNo.trim().toUpperCase();
			}
			
			if(complaint != null) {
				complaint = complaint.trim();
			}
			
			if(vehicleNo == null || vehicleNo.isEmpty()) {
				
				session.setAttribute("message", "Please select a vehicle!");
				session.setAttribute("messageType", "error");
				res.sendRedirect("addJobCard");
				return;
			}
			
			
			if (jcDAO.isAnActiveJob(vehicleNo)) {
	            session.setAttribute("message", "Cannot create Job Card: This vehicle already has an active Job Card that is not Delivered!");
	            session.setAttribute("messageType", "error");
	            res.sendRedirect("addJobCard");
	            return;
	        }
			
			BigDecimal amount = BigDecimal.ZERO;
			
			try {
	            if (amountValue != null && !amountValue.trim().isEmpty()) {
	                amount = new BigDecimal(amountValue.trim());
	            }
	        } catch (NumberFormatException e) {
	            session.setAttribute("message", "Invalid amount entered!");
	            session.setAttribute("messageType", "error");
	            res.sendRedirect("addJobCard");
	            return;
	        }
			
			if (amount.compareTo(BigDecimal.ZERO) < 0) {
	            session.setAttribute("message", "Amount cannot be negative!");
	            session.setAttribute("messageType", "error");
	            res.sendRedirect("addJobCard");
	            return;
	        }
			
			String jobNo = jcDAO.generateNextJobNo();
			
			Date inDate;
	        try {
	            if (inDateStr != null && !inDateStr.trim().isEmpty()) {
	                inDate = java.sql.Date.valueOf(inDateStr);
	            } else {
	                inDate = new Date();
	            }
	        } catch (Exception e) {
	            inDate = new Date();
	        }
	        
	        String status = "Received";
	        
	        JobCard JC = new JobCard(jobNo,vehicleNo,inDate,complaint,status,amount);
	        
	        boolean result = jcDAO.addJobCard(JC);
	        
	        if(result) {
	        	session.setAttribute("message", "Job Card " + jobNo + " created successfully!");
	            session.setAttribute("messageType", "success");
	        }
	        else {
	        	 session.setAttribute("message", "Failed to create Job Card!");
	             session.setAttribute("messageType", "error");
	        }
	        
	        res.sendRedirect("addJobCard");
	}
	
	
}