package com.vehicleservice.controller;

import java.io.IOException;


import com.vehicleservice.dao.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.getRequestDispatcher("/login.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if (user != null) user = user.trim();
        if (pass != null) pass = pass.trim();

        if (userDAO.validate(user, pass)) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            res.sendRedirect("index.jsp");
        } else {

            req.setAttribute("errorMessage", "Invalid Username or Password!");
            req.getRequestDispatcher("/login.jsp").forward(req, res);
        }
    }
}