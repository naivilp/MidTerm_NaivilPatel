<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Application Submitted</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: Arial, Helvetica, sans-serif;
            background-color: #f5f5f5;
            padding: 20px;
        }
        .container {
            max-width: 750px;
            margin: 0 auto;
            background: #fff;
            border: 2px solid #000;
        }
        .header {
            background-color: #000;
            color: #fff;
            text-align: center;
            padding: 15px;
            font-size: 22px;
            font-weight: bold;
        }
        .content {
            padding: 20px;
        }
        .success-msg {
            text-align: center;
            color: #006600;
            font-size: 16px;
            margin-bottom: 20px;
            font-weight: bold;
        }
        table {
            width: 100%;
            border-collapse: collapse;
        }
        table th, table td {
            border: 1px solid #000;
            padding: 10px;
            text-align: left;
            font-size: 13px;
        }
        table th {
            background-color: #333;
            color: #fff;
            width: 35%;
        }
        .back-link {
            display: block;
            text-align: center;
            margin-top: 20px;
            padding: 10px;
        }
        .back-link a {
            color: #000;
            font-weight: bold;
            text-decoration: underline;
            font-size: 14px;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="header">Application Confirmation</div>
    <div class="content">
        <p class="success-msg">Your application has been submitted successfully!</p>
        <table>
            <tr><th>Full Name</th><td>${application.fullName}</td></tr>
            <tr><th>Current Address</th><td>${application.currentAddress}</td></tr>
            <tr><th>Contact Number</th><td>${application.contactNumber}</td></tr>
            <tr><th>Email Address</th><td>${application.emailAddress}</td></tr>
            <tr><th>Highest Education</th><td>${application.highestEducation}</td></tr>
            <tr><th>Gender</th><td>${application.gender}</td></tr>
            <tr><th>Date Available</th><td>${application.dateAvailable}</td></tr>
            <tr><th>Desired Position</th><td>${application.desiredPosition}</td></tr>
            <tr><th>Desired Salary</th><td>$${application.desiredSalary}</td></tr>
            <tr><th>Authorized to Work</th><td>${application.authorizedToWork}</td></tr>
            <tr><th>Has Relatives</th><td>${application.hasRelatives}</td></tr>
            <tr><th>Relatives Explanation</th><td>${application.relativesExplanation}</td></tr>
        </table>
        <div class="back-link">
            <a href="index.html">Submit Another Application</a>
        </div>
    </div>
</div>
</body>
</html>
