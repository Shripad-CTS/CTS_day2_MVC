<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
	<head>
		<script src="https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"></script>	
	</head>
	<body>
		<table  class="">
			<tr>
				<th>ID</th>
				<th>NAME</th>
				<th>DEPARTMENT</th>
				<th>DESIGNATION</th>
				<th>SALARY</th>
				<th>ADDRESS</th>
			</tr>
			
			<c:forEach items="${empList}" var="emp">
				<tr>
					<td>${emp.id}</td>
					<td>${emp.name}</td>
					<td>${emp.department}</td>
					<td>${emp.designation}</td>
					<td>${emp.salary}</td>
					<td>${emp.address}</td>
				</tr>
				
			</c:forEach>
		</table>

	</body>
</html>		