<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 9/9/2025
  Time: 9:58 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Lỗi</title>
</head>
<body>
<h2 style="color:red"><%= request.getAttribute("error") %></h2>
<a href="create.jsp">Quay lại</a>

</body>
</html>
