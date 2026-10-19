<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="ITSD.Entity.PayCategory" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Employee Management</title>
    <style>
        table {
            border-collapse: collapse;
        }
        table, th, td {
            border: 1px solid;
            padding: 5px;
        }
        table tr td:nth-child(3) { text-align: center }
        table tr td:nth-child(4) { text-align: center }
        table tr td:nth-child(5) { text-align: right }
    </style>
</head>
<body>
<h2>Employee Management</h2>
<a href='<c:url value="/" />'>Home</a><br/>
<h3>Employee List
    <c:if test="${isAdmin}"> (Admin Mode)</c:if>
</h3>

<%-- Request Attributes provided by the Servlet --%>
<jsp:useBean id="list" type="java.util.List<ITSD.Entity.Employee>" scope="request"/>

<c:if test="${not empty error}">
    <div style="border: 1px solid darkred; color: red"><c:out value="${error}"/></div>
    <br/>
</c:if>

<a href="Edit"><button>Add Employee</button></a>
<br/><br/>

<table>
    <tr>
        <th>Department</th>
        <th>Employee</th>
        <th>Code</th>
        <c:if test="${isAdmin}">
            <th>Category</th>
            <th>Pay</th>
        </c:if>
    </tr>
    <c:forEach var="e" items="${list}">
        <tr>
            <td>${e.department.name}</td>
            <td>${e.name}</td>
            <td>${e.code}</td>
            <c:if test="${isAdmin}">
                <td>${e.payroll.category}</td>
                <td>${e.payroll.category == PayCategory.Hourly ? e.payroll.hourlyRate : e.payroll.annualSalary }</td>
            </c:if>
            <td><a href="Edit?id=${e.id}"><button>Edit</button></a></td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
