<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Your Cart - CD Shop</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>
    <h1>Your cart</h1>

    <table>
        <tr>
            <th>Quantity</th>
            <th>Description</th>
            <th class="right">Price</th>
            <th class="right">Amount</th>
            <th></th>
        </tr>
        <c:forEach var="item" items="${sessionScope.cart.items}">
        <tr>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="action" value="cart">
                    <input type="hidden" name="productCode" value="<c:out value='${item.product.code}'/>">
                    <input type="text" name="quantity" value="<c:out value='${item.quantity}'/>" id="quantity">
                    <input type="submit" value="Update">
                </form>
            </td>
            <td><c:out value='${item.product.description}'/></td>
            <td class="right">${item.product.priceCurrencyFormat}</td>
            <td class="right">${item.totalCurrencyFormat}</td>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="action" value="cart">
                    <input type="hidden" name="productCode" value="<c:out value='${item.product.code}'/>">
                    <input type="hidden" name="quantity" value="0">
                    <input type="submit" value="Remove Item">
                </form>
            </td>
        </tr>
        </c:forEach>
    </table>

    <c:choose>
        <c:when test="${empty sessionScope.cart || sessionScope.cart.count == 0}">
            <p>Your cart is empty.</p>
        </c:when>
        <c:when test="${sessionScope.cart.count == 1}">
            <p>You have 1 item in your cart.</p>
        </c:when>
        <c:otherwise>
            <p>You have <c:out value='${sessionScope.cart.count}'/> items in your cart.</p>
        </c:otherwise>
    </c:choose>

    <p><b>Total:</b> <i><c:out value='${sessionScope.cart.totalCurrencyFormat}'/></i></p>

    <p><b>To change the quantity</b>, enter the new quantity and click on the Update button.</p>

    <form action="cart" method="post">
        <input type="hidden" name="action" value="shop">
        <input type="submit" value="Continue Shopping">
    </form>

    <form action="cart" method="post">
        <input type="hidden" name="action" value="checkOut">
        <input type="submit" value="Check out">
    </form>

    <p><a href="index.html">Back to Home</a></p>
</body>
</html>
