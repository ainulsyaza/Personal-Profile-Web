<%-- 
    Document   : display
    Created on : May 27, 2026, 8:15:54 PM
    Author     : HP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<head>
    <title>Digital Profile Card</title>
    
    <style>

        body{
            font-family: Times New Roman;
            background: #ffe6f0;
        }

        .card{
            width: 450px;
            margin: 60px auto;
            background: #f3e6ff;
            padding: 30px;
            border-radius: 20px;
            text-align: center;
            box-shadow: 0px 4px 20px rgba(0,0,0,0.3);
        }

        h1{
            color: black;
        }

        p{
            font-size: 16px;
        }

        .bio{
            margin-top: 20px;
            background: #f3e6ff;
            padding: 15px;
            border-radius: 10px;
        }

    </style>

</head>
<body>

<div class="card">

    
    <h1>Profile Card</h1>
    <p>
         <strong>Full Name:</strong>
        <%= request.getAttribute("fullname") %>
    </p>

    <p>
        <strong>Student ID:</strong>
        <%= request.getAttribute("studentid") %>
    </p>

    <p>
        <strong>Program:</strong>
        <%= request.getAttribute("program") %>
    </p>

    <p>
        <strong>Email:</strong>
        <%= request.getAttribute("email") %>
    </p>

    <p>
        <strong>Hobbies:</strong>
        <%= request.getAttribute("hobbies") %>
    </p>

    <div class="bio">

        <h3>Professional Bio</h3>

        <p>
            <%= request.getAttribute("bio") %>
        </p>

    </div>

</div>

</body>
</html>