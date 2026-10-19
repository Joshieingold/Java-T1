<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="ITSD.Entity.PayCategory" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Employee Management</title>
    <style>
        .row { display: flex; }
        .column { flex: 50%; padding: 5px; }
    </style>
</head>
<body>
<h2>Employee Management</h2>
<a href='<c:url value="/" />'>Home</a><br/>
<h3>Employee
    ${e.id == 0 ? "Add" : "Edit"}
    <c:if test="${isAdmin}"> (Admin Mode)</c:if>
</h3>

<%-- Request Attributes provided by the Servlet --%>
<jsp:useBean id="e" type="ITSD.Entity.Employee" scope="request"/>
<jsp:useBean id="departmentList" type="java.util.List<ITSD.Entity.Department>" scope="request"/>

<c:if test="${not empty error}">
    <div style="width: 500px; border: 1px solid darkred; color: red"><c:out value="${error}"/></div>
    <br/>
</c:if>

<form method="post" style="width: 500px; padding: 5px; border: 1px solid black">
    <%-- we need a 'hidden' ID so we know which record is being updated --%>
    <input name="id" value="${e.id}" type="hidden" >

<div class="row">

    <div class="column">
    <label for="departmentID">Department:</label><br/>
    <select id="departmentID" name="departmentID" required>
        <c:forEach var="d" items="${departmentList}">
            <option value='<c:out value="${d.id}"/>'
                    <c:if test="${e.department.id == d.id}">selected</c:if>
            >
                <c:out value="${d.name}"/>
            </option>
        </c:forEach>
    </select>
    <br/><br/>

    <label for="name">Employee Name:</label><br/>
    <input id="name" name="name" value="${e.name}" type="text" autofocus required>
    <br><br>

    <label for="code">Employee Code:</label><br/>
    <input id="code" name="code" value="${e.code}" type="text" required>
    <br><br>

</div>

    <div class="column">
    <c:if test="${isAdmin}">
        <label for="categoryID">Pay Category:</label><br/>
        <select id="categoryID" name="categoryID" required>
            <option value="${PayCategory.Hourly}"
                <c:if test="${e.payroll.category == PayCategory.Hourly}">selected</c:if> >
                Hourly
            </option>
            <option value="${PayCategory.Salary}"
                <c:if test="${e.payroll.category == PayCategory.Salary}">selected</c:if> >
                Salary
            </option>
        </select>
        <br/><br/>

        <label for="hourly">Hourly Rate:</label><br/>
        <input id="hourly" name="hourly" value="${e.payroll.hourlyRate}" type="number" step="0.01">
        <br><br>

        <label for="salary">Annual Salary:</label><br/>
        <input id="salary" name="salary" value="${e.payroll.annualSalary}" type="number" >
        <br><br>

    </c:if>
</div>

    <br/><br/>
</div>
    <input type="submit" name="action" value="Save">
    <c:if test="${isAdmin && e.id >= 0}">
        <input type="submit" name="action" value="Delete">
    </c:if>
</form>

</body>
</html>
