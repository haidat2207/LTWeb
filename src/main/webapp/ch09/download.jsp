<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<c:import url="/includes/header.jsp" />
<body>
<h1>Download</h1>
<p>Album code: ${sessionScope.productCode}</p>
<p>Your Download is ready</p>
<p><a href="download?action=viewCookies">View All Cookies</a></p>
<p><a href="../index.jsp">View list of albums</a></p>

<c:import url="/includes/footer.jsp" />
</body>
</html>