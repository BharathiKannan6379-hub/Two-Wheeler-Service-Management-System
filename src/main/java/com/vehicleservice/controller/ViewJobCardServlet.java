package com.vehicleservice.controller;

import java.io.IOException;
import java.util.List;

import com.vehicleservice.dao.JobCardDAO;
import com.vehicleservice.model.JobCard;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewJobCards")
public class ViewJobCardServlet extends HttpServlet{
	
	private JobCardDAO jcDAO;

    @Override
    public void init() {
        jcDAO = new JobCardDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
    	String searchVehicle = req.getParameter("searchVehicle");
        List<JobCard> jobCards;

        if (searchVehicle != null && !searchVehicle.trim().isEmpty()) {
            jobCards = jcDAO.searchJobCards(searchVehicle.trim());
            req.setAttribute("searchVehicle", searchVehicle.trim());
        } else {
            jobCards = jcDAO.getAllJobCards();
        }

        req.setAttribute("jobCards", jobCards);
        req.getRequestDispatcher("/viewJobCards.jsp").forward(req, res);
    }
    
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String jobNo = req.getParameter("jobNo");
        String newStatus = req.getParameter("newStatus");

        if (jobNo != null && newStatus != null) {
            jcDAO.updateJobCardStatus(jobNo, newStatus);
        }

        res.sendRedirect("viewJobCards");
    }
    
}