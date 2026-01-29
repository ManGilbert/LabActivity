<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
    <title>Patient Registration</title>
</head>
<body>

<h2>Register Patient</h2>

<form action="${pageContext.request.contextPath}/PatientController" method="post">
    Full Name: <input type="text" name="fullName" required><br><br>
    Gender:
    <select name="gender">
        <option>Male</option>
        <option>Female</option>
    </select><br><br>
    Age: <input type="number" name="age" required><br><br>
    Phone: <input type="text" name="phone" required><br><br>

    <input type="submit" value="Register">
</form>

<hr>

<h2>Patients List</h2>

<table border="1" width="60%">
    <thead>
        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Gender</th>
            <th>Age</th>
            <th>Phone</th>
        </tr>
    </thead>
    <tbody id="patientTable">
<tbody>
    <c:forEach var="p" items="${patients}">
        <tr>
            <td>${p.id}</td>
            <td>${p.fullName}</td>
            <td>${p.gender}</td>
            <td>${p.age}</td>
            <td>${p.phone}</td>
        </tr>
    </c:forEach>
</tbody>
    </tbody>
</table>

</body>
<script>
    function loadPatients() {
        fetch('PatientAPI')
            .then(response => response.json())
            .then(data => {
                let table = document.getElementById("patientTable");
                table.innerHTML = "";

                data.forEach(p => {
                    let row = `
                        <tr>
                            <td>${p.id}</td>
                            <td>${p.fullName}</td>
                            <td>${p.gender}</td>
                            <td>${p.age}</td>
                            <td>${p.phone}</td>
                        </tr>
                    `;
                    table.innerHTML += row;
                });
            });
    }

    // Load patients when page loads
    window.onload = loadPatients;
</script>

</html>
