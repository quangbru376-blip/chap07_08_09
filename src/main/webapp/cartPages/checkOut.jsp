<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Check Out - CD Shop</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>
    <h1>Check Out</h1>

    <c:choose>
        <c:when test="${empty sessionScope.cart.items}">
            <p>Your cart is currently empty.</p>
        </c:when>
        <c:otherwise>
            <p>Thank you for your order! Here is your order summary:</p>
            <table>
                <tr>
                    <th>Quantity</th>
                    <th>Description</th>
                    <th class="right">Price</th>
                    <th class="right">Amount</th>
                </tr>
                <c:forEach var="item" items="${sessionScope.cart.items}">
                <tr>
                    <td><c:out value='${item.quantity}'/></td>
                    <td><c:out value='${item.product.description}'/></td>
                    <td class="right">${item.product.priceCurrencyFormat}</td>
                    <td class="right">${item.totalCurrencyFormat}</td>
                </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>

    <p><b>Total:</b> <i><c:out value='${sessionScope.cart.totalCurrencyFormat}'/></i></p>

    <form action="cart" method="post">
        <input type="hidden" name="action" value="back">
        <input type="submit" value="Back to shop">
    </form>

    <p><a href="index.html">Back to Home</a></p>
</body>
</html>
