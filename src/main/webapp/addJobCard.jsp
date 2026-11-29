<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.vehicleservice.model.Vehicle"%>

<%
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect("login");
        return;
    }
%>

<%
String nextJobNo = (String) request.getAttribute("nextJobNo");
List<Vehicle> vehicles = (List<Vehicle>) request.getAttribute("vehicles");
String todayDate = (String) request.getAttribute("todayDate");

if (nextJobNo == null) {

	response.sendRedirect("addJobCard");
	return;
}

String message = (String) session.getAttribute("message");
String messageType = (String) session.getAttribute("messageType");
if (message != null) {
    session.removeAttribute("message");
    session.removeAttribute("messageType");
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/addJobCard.css">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap"
			rel="stylesheet">
<title>Create JobCard</title>
</head>
<body>


		<nav class="navbar">
        	<div class="logo">MotoCare Service Center</div>
        	<div class="nav-links">
            	<a href="index.jsp">Home</a>
            	<a href="addVehicle.jsp">AddVehicle</a>
            	<a href="addJobCard.jsp">addJobCard</a>
            	<a href="viewVehicles">Vehicles</a>
           		<a href="viewJobCards">Job Cards</a>
            	<a href="summary">Summary</a>
        	</div>
    	</nav>

<div id="Job-Card">

	<h2>Create Service JobCard</h2>

	<%
	if (message != null) {
	%>
	<div
		class="<%="success".equals(messageType) ? "alert-success" : "alert-error"%>">
		<%=message%>
	</div>
	<%
	}
	%>
	

	<form action="addJobCard" method="post">


		<div>
			<label>JobCard Number</label> 
			<input type="text" value="<%= nextJobNo%>" readonly>

		</div>

		<div>
			<label>Choose Vehicle : </label> 
			<select name="vehicleNo" required>
			<option value="">Select</option>
			
			<%if (vehicles != null){
				for(Vehicle v : vehicles) {%>
				
				<option value ="<%= v.getVehicleNo()%>">
				
					<%=v.getVehicleNo() %>-<%=v.getModel() %>-<%=v.getOwnerName() %>
				
				</option>
				<%}
				
				}%>
			</select>

		</div>
		
		<div >
            <label>Service In-Date *</label>
            <input type="date" name="inDate" value="<%= todayDate %>" max="<%= todayDate %>"  required />
        </div>
        
        <div >
            <label>Customer Complaint / Issues *</label>
            <textarea name="complaint" rows="3" 
                      placeholder="e.g. Engine oil change, brake check" required>
             </textarea>
        </div>
        
        <div>
    		<label>Estimated Amount (₹) *</label><br>
    		<input type="number" name="amount" min="0" step="0.01" placeholder="e.g. 1200.00" required />
		</div>
		<br>
        
         <div >
            <label>Initial Status</label>
            <input type="text" value="Received" readonly/>
        </div>
        
        
        <button type="submit">Create Job Card</button>

	</form>
	
</div>

	<script>
        if (window.history.replaceState) {
            window.history.replaceState(null, null, window.location.href);
        }
    </script>

</body>
</html>