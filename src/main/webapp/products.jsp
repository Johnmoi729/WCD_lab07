<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Danh Sách Sản Phẩm</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<h1>Danh sách sản phẩm</h1>

<c:choose>
    <c:when test="${empty sessionScope.products}">
        <p>Không có sản phẩm nào</p>
    </c:when>
    <c:otherwise>
        <table>
            <tr>
                <th>Tên</th>
                <th>Giá (VND)</th>
            </tr>
            <c:forEach var="product" items="${sessionScope.products}">
                <tr>
                    <td>${product.name}</td>
                    <td>${product.price}</td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>

<a href="product-form.html">Thêm sản phẩm mới</a>
</body>
</html>