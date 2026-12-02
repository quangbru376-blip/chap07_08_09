<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>
    <h1>Downloads</h1>

    <h2><c:out value='${product.description}'/></h2>

    <table>
    <tr>
        <th>Song title</th>
        <th>Audio Format</th>
    </tr>
    <tr>
        <td>You Are a Star</td>
        <td><a href="/musicStore/sound/${product.code}/star.mp3">MP3</a></td>
    </tr>
    <tr>
        <td>Don't Make No Difference</td>
        <td><a href="/musicStore/sound/${product.code}/no_difference.mp3">MP3</a></td>
    </tr>
    </table>

    <p><a href="download?action=viewAlbums">View list of albums</a></p>
    <p><a href="download?action=viewCookies">View all cookies</a></p>
    <p><a href="index.html">Back to Home</a></p>
</body>
</html>
