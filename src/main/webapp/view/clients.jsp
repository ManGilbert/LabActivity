<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:if test="${empty sessionScope.boss}">
    <c:redirect url="bossLogin"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
    <title>Registered Clients</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body class="container mt-4">

<h2>Registered Clients</h2>

<a href="view/home.jsp" class="btn btn-secondary mb-3">Back to Home</a>

<table class="table table-bordered table-striped">
    <thead>
        <tr>
            <th>#</th>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Address</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="client" items="${clients}" varStatus="status">
            <tr>
                <td>${status.index + 1}</td>
                <td>${client.name}</td>
                <td>${client.email}</td>
                <td>${client.phone}</td>
                <td>${client.address}</td>
            </tr>
        </c:forEach>
        <c:if test="${empty clients}">
            <tr>
                <td colspan="5" class="text-center">No clients registered yet.</td>
            </tr>
        </c:if>
    </tbody>
</table>

</body>
</html>
