<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ page import="java.util.Map" %>
<%
    Map<String, Object> bill = (Map<String, Object>) request.getAttribute("bill");
    if (bill == null) {
        response.sendRedirect("viewJobCards");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/bill.css">
<title>Invoice - <%= bill.get("jobNo") %>  MotoCare</title>
</head>
<body>


    <div class="action-bar">
        <a href="viewJobCards" class="btn btn-back">← Back to Job Cards</a>
        <button onclick="window.print()" class="btn btn-print">🖨️ Print / Save as PDF</button>
    </div>

    <div class="invoice-card">
       
        <div class="header">
            <div class="brand">
                <h1>MotoCare Service Center</h1>
                <p>Two-Wheeler Repair & Periodic Maintenance</p>
                <p>Phone: +91 98765 43210 | Email: service@motocare.com</p>
            </div>
            <div class="invoice-meta">
                <h2>SERVICE BILL</h2>
                <p><strong>Job Card No:</strong> <%= bill.get("jobNo") %></p>
                <p><strong>Date:</strong> <%= bill.get("inDate") %></p>
                <p><strong>Status:</strong> <span style="color:#16a34a; font-weight:600;">PAID & DELIVERED</span></p>
            </div>
        </div>

        
        <div class="details-grid">
            <div class="details-col">
                <h3>Customer Details</h3>
                <p><strong>Owner Name:</strong> <%= bill.get("ownerName") %></p>
                <p><strong>Mobile:</strong> <%= bill.get("mobile") %></p>
            </div>
            <div class="details-col">
                <h3>Vehicle Details</h3>
                <p><strong>Vehicle No:</strong> <%= bill.get("vehicleNo") %></p>
                <p><strong>Model:</strong> <%= bill.get("model") %></p>
            </div>
        </div>

        
        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th style="width: 10%;">#</th>
                        <th style="width: 65%;">Service / Complaint Description</th>
                        <th style="width: 25%;" class="amount-col">Amount (₹)</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>1</td>
                        <td><%= bill.get("complaint") %></td>
                        <td class="amount-col">₹<%= bill.get("amount") %></td>
                    </tr>
                </tbody>
            </table>
        </div>

        
        <div class="total-box">
            <table class="total-table">
                <tr>
                    <td>Subtotal:</td>
                    <td class="amount-col">₹<%= bill.get("amount") %></td>
                </tr>
                <tr>
                    <td>GST (0%):</td>
                    <td class="amount-col">₹0.00</td>
                </tr>
                <tr class="total-row">
                    <td>Total Paid:</td>
                    <td class="amount-col">₹<%= bill.get("amount") %></td>
                </tr>
            </table>
        </div>

       
        <div class="footer">
            <div class="thanks">
                <p>Thank you for choosing MotoCare!</p>
                <p>Service warranty valid for 15 days from delivery date.</p>
            </div>
            <div class="signature-box">
                <div class="signature-line"></div>
                <span>Authorized Signatory</span>
            </div>
        </div>
    </div>



</body>
</html>