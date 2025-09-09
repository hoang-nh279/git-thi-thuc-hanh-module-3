<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Thêm Mặt Bằng</title></head>
<body>
<h2>Thêm mới Mặt Bằng</h2>
<form action="matbang" method="post">
    Mã mặt bằng: <input type="text" name="maMb" required><br>
    Diện tích: <input type="number" name="dienTich" min="21" required><br>
    Trạng thái:
    <select name="trangThai">
        <option value="Trống">Trống</option>
        <option value="Hạ tầng">Hạ tầng</option>
        <option value="Đầy đủ">Đầy đủ</option>
    </select><br>
    Tầng: <input type="number" name="tang" min="1" max="15" required><br>
    Loại văn phòng:
    <select name="loaiVp">
        <option value="Văn phòng chia sẻ">Văn phòng chia sẻ</option>
        <option value="Văn phòng trọn gói">Văn phòng trọn gói</option>
    </select><br>
    Mô tả: <textarea name="moTa"></textarea><br>
    Giá cho thuê: <input type="number" name="gia" min="1000001" required> VND<br>
    Ngày bắt đầu: <input type="text" name="startDate" placeholder="dd/mm/yyyy" required><br>
    Ngày kết thúc: <input type="text" name="endDate" placeholder="dd/mm/yyyy" required><br>
    <input type="submit" value="Lưu">
</form>
</body>
</html>
