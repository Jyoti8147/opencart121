<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<title>Edit Device</title>
<style>
       body {
           font-family: Arial, sans-serif;
           background-color: #eef2f3;
           padding: 50px;
           text-align: center;
       }
       form {
           background: white;
           display: inline-block;
           padding: 20px;
           border-radius: 5px;
           box-shadow: 0 0 10px #aaa;
           font-size: 0.9em;
       }
       label {
           display: block;
           margin-bottom: 5px;
           font-weight: bold;
           text-align: left;
       }
       input, select { 
           margin: 10px 0;
           padding: 8px;
           width: 220px;
           box-sizing: border-box; 
       }
       button {
        background-color: #007bff;
        padding: 8px 16px;
        color: white;
        border: none;
        cursor: pointer;
        text-decoration: none;
        display: inline-block;
        border-radius: 4px;
    }
       button:hover {
           background-color: #0056b3;
       }
       .nav-buttons {
           margin-top: 20px;
       }
       .nav-buttons a.back-button {
           background-color: #6c757d;
           color: white;
           padding: 8px 16px;
           text-decoration: none;
           border-radius: 4px;
           display: inline-block;
       }
       .nav-buttons a.back-button:hover {
           background-color: #5a6268;
       }
       
</style>
<script>
       function updateEmployeeId() {
           var select = document.getElementById("employeeSelect");
           var empId = select.options[select.selectedIndex].getAttribute("data-id");
           document.getElementById("employee_id").value = empId;
       }
</script>
</head>
<body>
<h2>Edit Device</h2>
<form action="UpdateDeviceServlet" method="post">
<label for="employeeSelect">Employee Name:</label>
<select id="employeeSelect" name="employee_name" onchange="updateEmployeeId()" required>
<option value="">--Select Employee--</option>
<%
           String selectedEmpName = (String) request.getAttribute("selected_employee_name");
           String selectedEmpId = (String) request.getAttribute("selected_employee_id");
           List<Map<String, String>> employees = (List<Map<String, String>>) request.getAttribute("employees");
           if (employees != null) {
               for (Map<String, String> emp : employees) {
                   String empName = emp.get("employee_name");
                   String empId = emp.get("employee_id");
                   String selected = (empName != null && empName.equals(selectedEmpName)) ? "selected" : "";
       %>
<option value="<%= empName %>" data-id="<%= empId %>" <%= selected %>>
<%= empName %>
</option>
<%
               }
           }
%>
</select>
<label for="employee_id">Employee ID:</label>
<input type="text" id="employee_id" name="employee_id"
          value="<%= selectedEmpId != null ? selectedEmpId : "" %>" readonly />
<input type="hidden" name="original_device_id"
          value="<%= request.getAttribute("device_id") != null ? request.getAttribute("device_id") : "" %>" />
<label for="device_id">Device ID:</label>
<input type="text" id="device_id" name="device_id"
          value="<%= request.getAttribute("device_id") != null ? request.getAttribute("device_id") : "" %>"
          required />
<label for="device_name">Device Name:</label>
<input type="text" id="device_name" name="device_name"
          value="<%= request.getAttribute("device_name") != null ? request.getAttribute("device_name") : "" %>"
          required />
 <br>
<button type="submit">Update</button>
</form>
<div class="nav-buttons">
<a href="ListDevicesServlet" class="back-button">Go Back</a>
</div>
</body>
</html>