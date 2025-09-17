<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<title>All Devices</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #eef2f3;
        padding: 20px;
    }
    table {
        width: 80%;
        margin: auto;
        border-collapse: collapse;
        background: white;
        box-shadow: 0px 0px 10px #aaa;
    }
    th, td {
        padding: 10px;
        border: 1px solid #ccc;
        text-align: center;
    }
    th {
        background-color: #007bff;
        color: white;
    }
    h2 {
        text-align: center;
    }
    .back-btn {
        display: block;
        width: fit-content;
        margin: 20px auto;
        padding: 8px 16px;
        background-color: #28a745;
        color: white;
        text-decoration: none;
        border-radius: 4px;
    }
    .back-btn:hover {
        background-color: #218838;
    }
</style>
</head>
<body>
<h2>All Devices</h2>
<%
    List<Map<String, String>> devices = (List<Map<String, String>>) request.getAttribute("deviceList");
    if (devices != null && !devices.isEmpty()) {
%>
<table>
<tr>
<th>Employee ID</th>
<th>Employee Name</th>
<th>Device ID</th>
<th>Device Name</th>
</tr>
<% for (Map<String, String> device : devices) { %>
<tr>
<td><%= device.get("employee_id") %></td>
<td><%= device.get("employee_name") %></td>
<td><%= device.get("device_id") %></td>
<td><%= device.get("device_name") %></td>
</tr>
<% } %>
</table>
<% } else { %>
<p style="text-align:center; font-weight: bold;">No devices found.</p>
<% } %>
<a href="login.html" class="back-btn">Go Back</a>
</body>
</html>