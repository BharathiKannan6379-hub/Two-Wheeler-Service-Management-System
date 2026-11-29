<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.vehicleservice.model.JobCard"%>

<%
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect("login");
        return;
    }
%>

<%
    List<JobCard> jobCards = (List<JobCard>) request.getAttribute("jobCards");
    if (jobCards == null) {
        response.sendRedirect("viewJobCards");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/viewJobCards.css">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap"
			rel="stylesheet">
<title>View Job Cards</title>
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



	<div class="jobcards-container">
		<h2>Service Job Cards List</h2>
		
		  <div class="search-box-container">
            <form action="viewJobCards" method="get" class="search-form">
                <input type="text" name="searchVehicle" 
                       placeholder="Search by Vehicle No (e.g. TN-76...)" 
                       value="<%= request.getAttribute("searchVehicle") != null ? request.getAttribute("searchVehicle") : "" %>" />
                <button type="submit" class="search-btn">Search</button>
                <% if (request.getAttribute("searchVehicle") != null && !((String)request.getAttribute("searchVehicle")).isEmpty()) { %>
                    <a href="viewJobCards" class="clear-btn">Clear Filter</a>
                <% } %>
            </form>
        </div>
        
        

		<% if (jobCards.isEmpty()) { %>
		<p>No job cards found.</p>
		<% } else { %>

		<table class="jobcards-table">

			<thead>
				<tr>
					<th>Job_No</th>
					<th>Vehicle No</th>
					<th>In_Date</th>
					<th>Complaint</th>
					<th>Amount</th>
					<th>Status</th>
					<th>Update Status</th>
				</tr>

			</thead>

			<tbody>

				<% for (JobCard jc : jobCards) { %>
				<tr>
					<td><strong><%= jc.getJobNo() %></strong></td>
					<td><%= jc.getVehicleNo() %></td>
					<td><%= jc.getInDate() %></td>
					<td><%= jc.getComplaint() %></td>
					<td>₹<%= jc.getAmount() %></td>
					<td>
						<% String st = jc.getStatus(); %> <span
						class="badge <%= "Received".equalsIgnoreCase(st) ? "badge-received" :
                                                   "In_Progress".equalsIgnoreCase(st) ? "badge-inprogress" :
                                                   "Ready".equalsIgnoreCase(st) ? "badge-completed" : "badge-delivered" %>">
							<%= "In_Progress".equalsIgnoreCase(st) ? "In Progress" : st %>
					</span>
					</td>
					
					
					<td>
					
						<% if("Delivered".equalsIgnoreCase(st)) { %>
								
										<span style="color:#64748b; font-size:12px; margin-right:6px;"> Locked</span>
    								
   									 <a href="bill?jobNo=<%= jc.getJobNo() %>" target="_blank" class="btn-bill">Print Bill</a>
						<% } else { %>
					
						<form action="viewJobCards" method="post" class="status-form">

   						 		<input type="hidden" name="jobNo"
           								value="<%= jc.getJobNo() %>" />

   						 		<select name="newStatus" class="status-select">

       							 <option value="Received"
            						<%= "Received".equalsIgnoreCase(st) ? "selected" : "" %>>
           								 Received
        						</option>

        						<option value="In_Progress"
           								 <%= "In_Progress".equalsIgnoreCase(st) ? "selected" : "" %>>
           								 In Progress
        						</option>

        						<option value="Ready"
            							<%= "Ready".equalsIgnoreCase(st) ? "selected" : "" %>>
            						Ready
        						</option>

        						<option value="Delivered"
            							<%= "Delivered".equalsIgnoreCase(st) ? "selected" : "" %>>
            							Delivered
        					</option>

    							</select>

    							<button type="submit" class="update-btn">Update</button>

						</form>
                    	 
                     <%} %>	
				</td>
					
				</tr>
				<%} %>			
					
			</tbody>

		</table>


		<% } %>
		
		<div class="jobcard-actions">
        	<a href="addJobCard">+ Create New Job Card</a>
       		<a href="viewVehicles">View All Vehicles</a>
   		 </div>


	</div>

</body>
</html>