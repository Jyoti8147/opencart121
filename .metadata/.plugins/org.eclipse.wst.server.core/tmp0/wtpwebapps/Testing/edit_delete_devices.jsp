<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ page import="java.util.*"%>
<!DOCTYPE html>
<html>
<head>
    <title>Edit / Delete Devices</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #eef2f3;
            padding: 20px;
            text-align: center; /* Center align content */
        }
        table {
            width: 80%;
            margin: 20px auto; /* Add margin for spacing and center table */
            border-collapse: collapse;
            background: white;
            box-shadow: 0px 0px 10px #aaa;
        }
        th, td {
            padding: 12px; /* Slightly more padding */
            border: 1px solid #ddd; /* Lighter border */
            text-align: center;
        }
        th {
            background-color: #007bff;
            color: white;
        }
        tr:nth-child(even) { /* Zebra striping for better readability */
            background-color: #f2f2f2;
        }
        a {
            padding: 8px 12px; /* Slightly larger buttons */
            background-color: #28a745;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            margin: 0 5px;
            display: inline-block;
            transition: background-color 0.3s ease; /* Smooth hover effect */
        }
        a:hover {
            background-color: #218838; /* Darker green on hover */
        }
        a.delete {
            background-color: #dc3545;
        }
        a.delete:hover {
            background-color: #c82333; /* Darker red on hover */
        }
        .no-devices {
            font-weight: bold;
            color: #555;
            margin-top: 30px; /* More space above the message */
        }
        .nav-buttons { /* Style for navigation buttons */
            margin-top: 30px;
        }
        .nav-buttons a {
            background-color: #17a2b8; /* Info button style */
            margin: 0 10px;
        }
        .nav-buttons a:hover {
            background-color: #138496;
        }
        .logout-button { /* Style for logout button */
            position: absolute;
            top: 20px;
            right: 20px;
        }
        .logout-button a {
            background-color: #6c757d; /* Secondary button style */
        }
        .logout-button a:hover {
            background-color: #5a6268;
        }
        .main-title { /* Style for the main welcome title */
            font-size: 2.5em;
            margin-bottom: 10px;
            color: #333;
        }
        .subtitle { /* Style for the subtitle */
            font-size: 1.5em;
            color: #555;
        }
    </style>
</head>
<body>
<div class="logout-button">
    <a href="login.html" class="button-link">Logout</a>
</div>

<h1 class="main-title">Welcome to Device Inventory</h1>
<h2 class="subtitle">Edit / Delete Devices</h2>

<%
    // Retrieve the device list from request attribute
    List<Map<String, String>> devices = (List<Map<String, String>>) request.getAttribute("deviceList");

    if (devices != null && !devices.isEmpty()) {
%>
    <table>
        <thead>
            <tr>
                <th>Employee ID</th>
                <th>Employee Name</th>
                <th>Device ID</th>
                <th>Device Name</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <%
                for (Map<String, String> device : devices) {
            %>
            <tr>
                <td><%= device.get("employee_id") %></td>
                <td><%= device.get("employee_name") %></td>
                <td><%= device.get("device_id") %></td>
                <td><%= device.get("device_name") %></td>
                <td>
                    <a href="EditDeviceServlet?device_id=<%= device.get("device_id") %>">Edit</a>
                    <a href="DeleteDeviceServlet?device_id=<%= device.get("device_id") %>"
                       onclick="return confirm('Are you sure you want to delete this device?');"
                       class="delete">Delete</a>
                </td>
            </tr>
            <% } %>
        </tbody>
    </table>
<%
    } else {
%>
    <p class="no-devices">No devices found.</p>
<%
    }
%>

<div class="nav-buttons">
    <a href="add_edit.jsp" class="button-link">Add New Device</a>
    <a href="search.html" class="button-link">Search Devices</a>
</div>

</body>
</html>