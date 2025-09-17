<%@ page import="java.sql.*" %>
<%@ page import="com.example.DBUtil" %>
<!DOCTYPE html>
<html>
<head>
<title>Inventory Management System (I</title>
<style>
    body {
        font-family: Arial;
        background-color: #eef2f3;
        text-align: center;
        padding-top: 50px;
    }
    form {
        background: white;
        display: inline-block;
        padding: 20px;
        border-radius: 5px;
        box-shadow: 0px 0px 10px #aaa;
    }
    input, select { 
    margin: 10px 0;
    padding: 8px;
    width: 220px;
    box-sizing: border-box; 
    }
    button, a.button-link {
        background-color: #007bff;
        padding: 8px 16px;
        color: white;
        border: none;
        cursor: pointer;
        text-decoration: none;
        display: inline-block;
        border-radius: 4px;
    }
    button:hover, a.button-link:hover {
        background-color: #0056b3;
    }
    .nav-buttons {
        margin-top: 20px;
    }
    .nav-buttons a {
        margin: 0 10px;
    }
    .logout-button {
        position: absolute;
        top: 20px;
        right: 20px;
    }
    .logout-button a {
        background-color: #dc3545;
        color: white;
        padding: 8px 16px;
        text-decoration: none;
        border-radius: 4px;
        display: inline-block;
    }
    .logout-button a:hover {
        background-color: #c82333;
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
<script>
    function fillEmployeeId() {
        var dropdown = document.getElementById("employee_name");
        var selected = dropdown.options[dropdown.selectedIndex];
        document.getElementById("employee_id").value = selected.getAttribute("data-id");
    }

    // ✅ Show popup if success param is present
    window.onload = function() {
        const params = new URLSearchParams(window.location.search);
        if (params.get("success") === "true") {
            alert("✅ Device added successfully!");
        }
    }
</script>
</head>
<body>
<div class="logout-button">
    <a href="login.html" class="button-link">Logout</a>
</div>

<h1 class="main-title">Welcome to Inventory Management System</h1>
<h2 class="subtitle">Add Device</h2>

<form action="AddDeviceServlet" method="post">
    <select id="employee_name" name="employee_name" onchange="fillEmployeeId()" required>
        <option value="">-- Select Employee --</option>
        <%
            try (Connection conn = DBUtil.getConnection();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT employeeid, employeename FROM users")) {
                while (rs.next()) {
                    String empId = rs.getString("employeeid");
                    String empName = rs.getString("employeename");
        %>
        <option value="<%= empName %>" data-id="<%= empId %>"><%= empName %></option>
        <%
                }
            } catch (Exception e) {
                out.println("<option disabled>Error loading employees</option>");
                e.printStackTrace();
            }
        %>
    </select><br>
    <input type="text" id="employee_id" name="employee_id" placeholder="Employee ID" readonly required><br>
    <input type="text" name="device_id" placeholder="Enter Device ID" required><br>
    <input type="text" name="device_name" placeholder="Enter Device Name" required><br>
    <button type="submit">Add</button>
</form>

<div class="nav-buttons">
    <a href="ListDevicesServlet" class="button-link">Edit / Delete </a>
    <a href="search.html" class="button-link">Search</a>
</div>
</body>
</html>