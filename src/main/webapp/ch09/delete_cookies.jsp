<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<c:import url="/includes/header.jsp" />
<body>
<h1>Cookies deleted</h1>
<p>All persistent cookies have been deleted.</p>
<a href="${pageContext.request.contextPath}/index.jsp">View list of albums</a>
<c:import url="/includes/footer.jsp" />
</body>
</html>