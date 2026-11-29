<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    String user = (session != null) ? (String) session.getAttribute("user") : null;
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/index.css">
		<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap"
			rel="stylesheet">
<title>MotoCare Service Center</title>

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
            <% if (user != null) {%>
            	<a href="logout" style="background:#334155; color:white;">Logout</a>
            <%}else{ %>
            <a href="login" style="background: #f1f5f9; color:#334155;">Login</a>
            
            <%} %>
        </div>
    </nav>
    

    <main class="main-container">
        

        <div class="card">
            <h3>Vehicle Management</h3>
            <p>Register new two-wheelers with customer details, phone numbers, and vehicle models.</p>
            <div class="card-links">
                <a href="addVehicle.jsp" class="btn-card primary">+ Add New Vehicle</a>
                <a href="viewVehicles" class="btn-card secondary">View All Vehicles</a>
            </div>
        </div>


        <div class="card">
            <h3>Job Card Operations</h3>
            <p>Log service complaints, and track status from Received to Delivered.</p>
            <div class="card-links">
                <a href="addJobCard" class="btn-card primary">+ Create Job Card</a>
                <a href="viewJobCards" class="btn-card secondary">View All Job Cards</a>
            </div>
        </div>


        <div class="card">
            <h3>Service Analytics</h3>
            <p>Check total counts of Received, Ready, and Delivered jobs in real-time.</p>
            <div class="card-links">
                <a href="summary" class="btn-card gold">View Summary Dashboard</a>
            </div>
        </div>

    </main>

    <footer>
        <p>&copy; 2026 MotoCare Service Center. All Rights Reserved.</p>
    </footer>

</body>
</html>

