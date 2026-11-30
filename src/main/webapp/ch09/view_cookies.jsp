<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<c:import url="/includes/header.jsp" />
<body>
<h1>Cookies</h1>
<p>Here is a list of the cookies on your browser:</p>

<table border="1">
    <tr>
        <th>Name</th>
        <th>Value</th>
    </tr>
    <c:forEach var="c" items="${cookie}">
        <tr>
            <td>${c.value.name}</td>
            <td>${c.value.value}</td>
        </tr>
    </c:forEach>
</table>

<a href="${pageContext.request.contextPath}/index.jsp">View list of albums</a>

<c:import url="/includes/footer.jsp" />
</body>
</html>