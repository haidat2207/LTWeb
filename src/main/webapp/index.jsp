<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<c:import url="/includes/header.jsp" />
<body>
<h1>Shopping</h1>

<h2>List of albums</h2>

<table border="1">
    <tr>
        <th>Album</th>
        <th>Price</th>
        <th>Download</th>
        <th>Cart</th>
    </tr>

    <tr>
        <td>86 (the band) - True Life Songs and Pictures</td>
        <td>$14.95</td>
        <td><a href="download?action=checkUser&productCode=8601">Download</a></td>
        <td>
            <form action="cart" method="post">
                <input type="hidden" name="productID" value="pid01">
                <input type="hidden" name="productName" value="86 (the band) - True Life Songs and Pictures">
                <input type="hidden" name="productPrice" value="14.95">
                <input type="submit" value="Add To Cart">
            </form>
        </td>
    </tr>

    <tr>
        <td>Paddlefoot - The first CD</td>
        <td>$12.95</td>
        <td><a href="download?action=checkUser&productCode=pf01">Download</a></td>
        <td>
            <form action="cart" method="post">
                <input type="hidden" name="productID" value="pid02">
                <input type="hidden" name="productName" value="Paddlefoot - The first CD">
                <input type="hidden" name="productPrice" value="12.95">
                <input type="submit" value="Add To Cart">
            </form>
        </td>
    </tr>

    <tr>
        <td>Paddlefoot - The second CD</td>
        <td>$14.95</td>
        <td><a href="download?action=checkUser&productCode=pf02">Download</a></td>
        <td>
            <form action="cart" method="post">
                <input type="hidden" name="productID" value="pid03">
                <input type="hidden" name="productName" value="Paddlefoot - The second CD">
                <input type="hidden" name="productPrice" value="14.95">
                <input type="submit" value="Add To Cart">
            </form>
        </td>
    </tr>

    <tr>
        <td>Joe Rut - Genuine Wood Grained Finish</td>
        <td>$14.95</td>
        <td><a href="download?action=checkUser&productCode=jr01">Download</a></td>
        <td>
            <form action="cart" method="post">
                <input type="hidden" name="productID" value="pid04">
                <input type="hidden" name="productName" value="Joe Rut - Genuine Wood Grained Finish">
                <input type="hidden" name="productPrice" value="14.95">
                <input type="submit" value="Add To Cart">
            </form>
        </td>
    </tr>
</table>

<p><a href="cart">View Cart</a></p>

<p>
    <a href="download?action=viewCookies">View all cookies</a> |
    <a href="download?action=deleteCookies">Delete cookies</a>
</p>

<p>
    <a href="ch08/emailRegister.jsp">Email Register</a>
</p>

<c:import url="/includes/footer.jsp" />
</body>
</html>