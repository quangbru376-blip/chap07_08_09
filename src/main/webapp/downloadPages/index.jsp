<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>
    <h1>List of albums</h1>

    <p>User Email: <c:out value='${cookie.userEmail.value}'/></p>

    <c:if test="${not empty cookie.firstNameCookie.value}">
        <p>Welcome back, <c:out value='${cookie.firstNameCookie.value}'/></p>
    </c:if>

    <p>
        <a href="download?action=checkUser&amp;productCode=8601">
            86 (the band) - True Life Songs and Pictures
        </a><br>

        <a href="download?action=checkUser&amp;productCode=pf01">
            Paddlefoot - The First CD
        </a><br>

        <a href="download?action=checkUser&amp;productCode=pf02">
            Paddlefoot - The Second CD
        </a><br>

        <a href="download?action=checkUser&amp;productCode=jr01">
            Joe Rut - Genuine Wood Grained Finish
        </a>
    </p>

    <p><a href="download?action=viewCookies">View all cookies</a> | <a href="index.html">Back to Home</a></p>
</body>
</html>
