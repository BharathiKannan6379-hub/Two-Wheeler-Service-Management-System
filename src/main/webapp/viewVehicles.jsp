<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import = "java.util.List" %>
<%@ page import = "com.vehicleservice.model.Vehicle" %>
<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/viewVehicle.css">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap"
			rel="stylesheet">
<title>Vehicle list</title>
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

	<div class="vehicles-container">
		
			<h1>Registered Vehicles</h1>
			
			
			<% List<Vehicle> vehicles= (List<Vehicle>) request.getAttribute("vehicles");
			
			if (vehicles == null) {
		        response.sendRedirect("viewVehicles");
		        return;
		    }
			
			
			%>
			
			<% if(vehicles != null && !vehicles.isEmpty()) { %>
			
			<table class ="vehicles-table">
			
					
					<thead>
					<tr>
						<th>Vehicle Number</th>
						<th>Owner Name</th>
						<th>Mobile_No</th>
						<th>Model</th>
					</tr>
					</thead>
					
					
					<tbody>
					<% for(Vehicle vehicle : vehicles) { %>
					
					
							<tr>
							
								<td><%= vehicle.getVehicleNo() %></td>
								<td><%= vehicle.getOwnerName() %></td>
								<td><%= vehicle.getMobile() %></td>
								<td><%= vehicle.getModel() %></td>
							</tr>
							
					<% } %>
					</tbody>
					
			</table>
			
			<% } else{ %>
			
				 <p>No Vehicles Found!</p>
			
			<% } %>
			
			<br>
			
			<a href = "addVehicle.jsp" class="add-btn">+ Add New</a>
	</div>

</body>
</html>