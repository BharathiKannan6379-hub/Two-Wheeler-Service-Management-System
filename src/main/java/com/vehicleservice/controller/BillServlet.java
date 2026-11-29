package com.vehicleservice.controller;

import java.io.IOException;

import java.util.Map;

import com.vehicleservice.dao.JobCardDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/bill")
public class BillServlet extends HttpServlet {

    private JobCardDAO jcDAO;

    @Override
    public void init() {
        jcDAO = new JobCardDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String jobNo = req.getParameter("jobNo");

        if (jobNo == null || jobNo.trim().isEmpty()) {
            res.sendRedirect("viewJobCards");
            return;
        }

        Map<String, Object> bill = jcDAO.getBillDetails(jobNo.trim());

        if (bill.isEmpty()) {
            res.sendRedirect("viewJobCards");
            return;
        }

        req.setAttribute("bill", bill);
        req.getRequestDispatcher("/bill.jsp").forward(req, res);
    }
}