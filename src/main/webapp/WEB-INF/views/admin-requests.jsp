<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<style>
    body{
        font-family: Arial, sans-serif;
        background-color:#f5f5f5;
        margin:0;
    }

    .header{
        background-color:#333;
        color:white;
        padding:15px;
    }

    .header h2{
        display:inline;
    }

    .logout{
        float:right;
        color:white;
        text-decoration:none;
    }

    .container{
        width:80%;
        margin:20px auto;
    }

    table{
        width:100%;
        border-collapse:collapse;
        background:white;
    }

    th,td{
        border:1px solid #ccc;
        padding:10px;
        text-align:left;
    }

    th{
        background:#eaeaea;
    }

    .btn{
        padding:5px 10px;
        background:green;
        color:white;
        border:none;
        cursor:pointer;
    }

    .section-title{
        margin:20px 0 10px;
    }
</style>

</head>
<body>

<div class="header">
    <h2>Admin Dashboard</h2>

    <a class="logout"
       href="${pageContext.request.contextPath}/admin/logout">
        Logout
    </a>
</div>

<div class="container">

    <h3 class="section-title">
        Active Requests
    </h3>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Message</th>
            <th>Action</th>
        </tr>

        <c:forEach var="req" items="${activeRequests}">
            <tr>
                <td>${req.id}</td>
                <td>${req.name}</td>
                <td>${req.email}</td>
                <td>${req.message}</td>
                <td>
                    <form action="${pageContext.request.contextPath}/admin/contactus/archive"
                          method="post">

                        <input type="hidden"
                               name="id"
                               value="${req.id}">

                        <button class="btn" type="submit">
                            Archive
                        </button>

                    </form>
                </td>
            </tr>
        </c:forEach>
    </ta	ble>

    <h3 class="section-title">
        Archived Requests
    </h3>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Message</th>
        </tr>

        <c:forEach var="req" items="${archivedRequests}">
            <tr>
                <td>${req.id}</td>
                <td>${req.name}</td>
                <td>${req.email}</td>
                <td>${req.message}</td>
            </tr>
        </c:forEach>
    </table>

</div>

</body>
</html>