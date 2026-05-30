<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Contact Us</title>

<style>
    body{
        font-family: Arial, sans-serif;
        background-color:#f4f4f4;
    }
    .container{
        width:400px;
        margin:50px auto;
        background:white;
        padding:20px;
        border:1px solid #ccc;
    }
    h2{
        text-align:center;
        margin-bottom:20px;
    }
    label{
        display:block;
        margin-top:10px;
        margin-bottom:5px;
    }
    input, textarea{
        width:100%;
        padding:8px;
        border:1px solid #ccc;
    }
    textarea{
        height:100px;
    }
    .btn{
        width:100%;
        padding:10px;
        margin-top:15px;
        background-color:#007bff;
        color:white;
        border:none;
        cursor:pointer;
    }

    .success{
        color:green;
        text-align:center;
        margin-bottom:10px;
    }

    .error{
        color:red;
        text-align:center;
        margin-bottom:10px;
    }
</style>

</head>
<body>

<div class="container">

    <h2>Contact Us</h2>

    <% if(request.getAttribute("success") != null){ %>
        <div class="success">
            <%= request.getAttribute("success") %>
        </div>
    <% } %>

    <% if(request.getAttribute("error") != null){ %>
        <div class="error">
            <%= request.getAttribute("error") %>
        </div>
    <% } %>

    <form action="${pageContext.request.contextPath}/contactus" method="post">

        <label>Name</label>
        <input type="text" name="name" required>

        <label>Email</label>
        <input type="email" name="email" required>

        <label>Message</label>
        <textarea name="message" required></textarea>

        <button type="submit" class="btn">
            Submit
        </button>

    </form>

</div>

</body>
</html>