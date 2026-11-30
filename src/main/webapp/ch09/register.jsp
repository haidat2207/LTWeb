<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<c:import url="/includes/header.jsp" />
<body>
<h1>Register</h1>
<p>To register for our downloads, enter your name and email address below.</p>

<form action="download" method="post">
    <input type="hidden" name="action" value="registerUser">

    <label>Email:</label>
    <input type="email" name="email" required><br>

    <label>First Name:</label>
    <input type="text" name="firstName" required><br>

    <label>Last Name:</label>
    <input type="text" name="lastName" required><br>

    <label>&nbsp;</label>
    <input type="submit" value="Register">
</form>

<c:import url="/includes/footer.jsp" />
</body>
</html>