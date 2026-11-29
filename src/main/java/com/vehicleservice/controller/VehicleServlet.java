package com.vehicleservice.controller;

import java.io.IOException;

import com.vehicleservice.model.Vehicle;
import com.vehicleservice.dao.VehicleDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletRequest;
import java.io.PrintWriter;


@WebServlet("/addVehicle")

public class VehicleServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
		
		 HttpSession session = req.getSession(); 
		
		String vehicleNo = req.getParameter("vehicleNo");
		String ownerName = req.getParameter("ownerName");
		String mobile = req.getParameter("mobile");
		String model = req.getParameter("model");
		
		if (vehicleNo == null || vehicleNo.trim().isEmpty()) {
		    session.setAttribute("message", "Vehicle Number cannot be empty!");
		    session.setAttribute("messageType", "error");
		    res.sendRedirect("addVehicle.jsp");
		    return;
		}
		
		if (vehicleNo != null) {
            vehicleNo = vehicleNo.trim().toUpperCase();
        }
		if (ownerName == null || ownerName.trim().isEmpty()) {
		    session.setAttribute("message", "Owner Name cannot be empty!");
		    session.setAttribute("messageType", "error");
		    res.sendRedirect("addVehicle.jsp");
		    return;
		}
        if (mobile != null) {
            mobile = mobile.trim();
        }
        if (model != null) {
            model = model.trim();
        }
		
		if (mobile == null || !mobile.matches("[0-9]{10}")) {

			session.setAttribute("message",
			        "Invalid Mobile Number! Enter exactly 10 digits.");

			session.setAttribute("messageType", "error");

			res.sendRedirect("addVehicle.jsp");

			return;
	    }
		
		VehicleDAO vDAO = new VehicleDAO();
		
		if (vDAO.isMobileExists(mobile)) {
		    session.setAttribute("message", "This Mobile Number is already registered!");
		    session.setAttribute("messageType", "error");
		    res.sendRedirect("addVehicle.jsp");
		    return;
		}
		
	
		
		if (vDAO.isVehicleExists(vehicleNo)) {

		    session.setAttribute("message",
		        "Vehicle Number Already Exists!");

		    session.setAttribute("messageType", "error");

		    res.sendRedirect("addVehicle.jsp");

		    return;
		}
		
		Vehicle vehicle = new Vehicle(vehicleNo, ownerName, mobile, model);
		
		
		boolean result = vDAO.addVehicle(vehicle);
		
		
		 if (result) {

			    session.setAttribute("message",
			        "Vehicle Added Successfully!");

			    session.setAttribute("messageType", "success");

		} else {

			    session.setAttribute("message",
			        "Vehicle Addition Failed!");

			    session.setAttribute("messageType", "error");
			}

		 res.sendRedirect("addVehicle.jsp");

		
	}
}
