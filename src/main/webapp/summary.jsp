<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
    
<%@ page import="java.util.Map" %>
<%
    Map<String, Integer> counts = (Map<String, Integer>) request.getAttribute("counts");
    if (counts == null) {
        response.sendRedirect("summary");
        return;
    }

    int totalCount = counts.getOrDefault("Total", 0);
    int receivedCount = counts.getOrDefault("Received", 0);
    int readyCount = counts.getOrDefault("Ready", 0);
    int deliveredCount = counts.getOrDefault("Delivered", 0);
    int inProgressCount = counts.getOrDefault("In_Progress", 0);
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/summary.css">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap"
			rel="stylesheet">
<title>Service Summary</title>
</head>
<body>

		<nav class="navbar">
        	<div class="logo">MotoCare Service Center</div>
        	<div class="nav-links">
            	<a href="index.jsp">Home</a>
            	<a href="addVehicle.jsp">AddVehicle</a>
            	<a href="addJobCard.jsp">AddJobCard</a>
            	<a href="viewVehicles">Vehicles</a>
           		<a href="viewJobCards">Job Cards</a>
            	<a href="summary">Summary</a>
        	</div>
    	</nav>


	<div class="container">
    <h1>Service Summary Dashboard</h1>
    <p class="dashboard-subtitle">
    Overview of your vehicle service center
	</p>

    <div class="grid">
        <div class="card card-total">
            <div class="card-title">Total Records</div>
            <div class="card-value"><%= totalCount %></div>
        </div>

        <div class="card card-received">
            <div class="card-title">Received</div>
            <div class="card-value"><%= receivedCount %></div>
        </div>
        
        <div class="card card-inprogress">
        	<div class="card-title">In Progress</div>
        	<div class="card-value"><%= inProgressCount %></div>
    	</div>

        <div class="card card-ready">
            <div class="card-title">Ready</div>
            <div class="card-value"><%= readyCount %></div>
        </div>

        <div class="card card-delivered">
            <div class="card-title">Delivered</div>
            <div class="card-value"><%= deliveredCount %></div>
        </div>
    </div>
    
    </div>

</body>
</html>