<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<c:import url="/includes/header.jsp" />
<body>
<h1>Join our email list</h1>
<p>To join our email list, enter your name and
    email address below.</p>
<form action="${pageContext.request.contextPath}/emailList" method="post">
    <input type="hidden" name="action" value="add">

    <label>Email:</label>
    <input type="email" name="email" required><br>

    <label>First Name:</label>
    <input type="text" name="firstName" required><br>

    <label>Last Name:</label>
    <input type="text" name="lastName" required><br>

    <label>&nbsp;</label>
    <input type="submit" value="Join Now" id="submit">
</form>
<c:import url="/includes/footer.jsp" />
<a href="${pageContext.request.contextPath}/index.jsp">View list of albums</a>
</body>

</html>