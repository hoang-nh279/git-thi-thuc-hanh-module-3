<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List,model.MatBang" %>
<html>
<head><title>Danh Sách Mặt Bằng</title></head>
<body>

<h2>Danh sách mặt bằng (Sắp xếp theo diện tích ↑)</h2>


<form method="get" action="matbang">
    Loại văn phòng:
    <select name="loaiVp">
        <option value="">--Tất cả--</option>
        <option value="Văn phòng chia sẻ">Văn phòng chia sẻ</option>
        <option value="Văn phòng trọn gói">Văn phòng trọn gói</option>
    </select>

    Giá tối đa: <input type="number" name="gia">

    Tầng: <input type="number" name="tang" min="1" max="15">

    <input type="submit" value="Tìm kiếm">
</form>

<a href="create.jsp">Thêm mặt bằng</a>
<table border="1">
    <tr>
        <th>Mã</th><th>Diện tích</th><th>Trạng thái</th><th>Tầng</th>
        <th>Loại VP</th><th>Mô tả</th><th>Giá</th><th>Bắt đầu</th><th>Kết thúc</th>
    </tr>
    <%
        List<MatBang> list = (List<MatBang>) request.getAttribute("list");
        if (list != null) {
            for (MatBang mb : list) {
    %>
    <tr>
        <td><%=mb.getMaMb()%></td>
        <td><%=mb.getDienTich()%></td>
        <td><%=mb.getTrangThai()%></td>
        <td><%=mb.getTang()%></td>
        <td><%=mb.getLoaiVp()%></td>
        <td><%=mb.getMoTa()%></td>
        <td><%=mb.getGia()%></td>
        <td><%=mb.getStartDate()%></td>
        <td><%=mb.getEndDate()%></td>
    </tr>
    <% } } %>
</table>
</body>
</html>
