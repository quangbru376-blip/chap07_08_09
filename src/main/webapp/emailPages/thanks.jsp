<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>

<body>
    <h1>Thanks for joining our email list</h1>

    <p>Here is the information that you entered:</p>

    <label>Email:</label>
    <span><c:out value='${user.email}'/></span><br>
    <label>First Name:</label>
    <span><c:out value='${user.firstName}'/></span><br>
    <label>Last Name:</label>
    <span><c:out value='${user.lastName}'/></span><br>

    <p>This email address was added to our list on ${requestScope.currentDate}</p>

    <h2>On our list:</h2>
    <table>
        <tr>
            <th></th>
            <th>Email address</th>
            <th>First name</th>
            <th>Last name</th>
        </tr>
        <tr>
            <td>First on our list</td>
            <td><c:out value='${sessionScope.users[0].email}'/></td>
            <td><c:out value='${sessionScope.users[0].firstName}'/></td>
            <td><c:out value='${sessionScope.users[0].lastName}'/></td>
        </tr>
        <tr>
            <td>Second on our list</td>
            <td><c:out value='${sessionScope.users[1].email}'/></td>
            <td><c:out value='${sessionScope.users[1].firstName}'/></td>
            <td><c:out value='${sessionScope.users[1].lastName}'/></td>
        </tr>
    </table>

    <p>For customer service, contact ${initParam.custServEmail}</p>

    <p>To enter another email address, click on the Back
    button in your browser or the Return button shown
    below.</p>

    <form action="emailList" method="get">
        <input type="hidden" name="action" value="join">
        <input type="submit" value="Return">
    </form>

    <p><a href="index.html">Back to Home</a></p>
</body>
</html>
