<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect("login");
        return;
    }
%>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<link rel="stylesheet"
	href="<%= request.getContextPath() %>/css/addVehicle.css">
<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap"
	rel="stylesheet">
<title>Add Vehicle</title>
</head>

<body>

	<nav class="navbar">
		<div class="logo">MotoCare Service Center</div>
		<div class="nav-links">
			<a href="index.jsp">Home</a> 
			<a href="addVehicle.jsp">AddVehicle</a>
			<a href="addJobCard.jsp">addJobCard</a> 
			<a href="viewVehicles">Vehicles</a>
			<a href="viewJobCards">Job Cards</a> <a href="summary">Summary</a>
		</div>
	</nav>

	<div id="form">

		<h2>Vehicle Registration</h2>


		<% String message=(String) session.getAttribute("message"); 
		String messageType=(String) session.getAttribute("messageType");
		if (message != null) {
	        session.removeAttribute("message");
	        session.removeAttribute("messageType");
	    }
		
		%>

		<% if (message !=null) { %>

		<% if ("success".equals(messageType)) { %>

		<p id="success">
			<%= message %>
		</p>

		<% } else { %>

		<p id="error">
			<%= message %>
		</p>

		<% } %>

		<% } %>



		<form action="addVehicle" method="post">

			<div class="input-group">
				<label>Vehicle Number : </label> <input type="text" name="vehicleNo"
					placeholder="Enter Vehicle Number"
					style="text-transform: uppercase;" required /> <br>
				<br>


			</div>

			<div class="input-group">

				<label>Owner_Name : </label> <input type="text" name="ownerName"
					placeholder="Enter Owner Name" required /> <br>
				<br>

			</div>
			<div class="input-group">
				<label>Mobile_No : </label> <input type="text" name="mobile"
					placeholder="Enter 10 Digit Mobile Number" required /> <br>
				<br>

			</div>

			<div class="input-group">
				<label>Vehicle_Model : </label> <input type="text" name="model"
					placeholder="Enter Vehicle Model" required /> <br>
				<br>

			</div>


			<button type="submit">Add vehicle</button>

		</form>

		<br>
		<br> <a href="viewVehicles">View All Vehicles</a>



	</div>
	
	<script>
        if (window.history.replaceState) {
            window.history.replaceState(null, null, window.location.href);
        }
    </script>

</body>

</html>