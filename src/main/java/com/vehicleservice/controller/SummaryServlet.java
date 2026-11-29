package com.vehicleservice.controller;

import java.io.IOException;
import java.util.Map;

import com.vehicleservice.dao.JobCardDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/summary")
public class SummaryServlet extends HttpServlet {

    private JobCardDAO jcDAO;

    @Override
    public void init() {
        jcDAO = new JobCardDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        Map<String, Integer> counts = jcDAO.getStatusCounts();
        req.setAttribute("counts", counts);
        req.getRequestDispatcher("/summary.jsp").forward(req, res);
    }
    
    
    
}