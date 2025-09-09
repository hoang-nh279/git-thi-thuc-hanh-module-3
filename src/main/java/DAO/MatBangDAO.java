package DAO;

import model.MatBang;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatBangDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/quanlymatbang";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";

    // Kết nối database
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new SQLException("MySQL JDBC Driver not found.");
        }
    }

    // Xóa mặt bằng theo mã
    public boolean deleteMatBang(String maMatBang) {
        String sql = "DELETE FROM MatBang WHERE MaMatBang = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maMatBang);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Lấy mặt bằng theo mã
    public MatBang getMatBangById(String maMatBang) {
        String sql = "SELECT * FROM MatBang WHERE MaMatBang = ?";
        MatBang mb = null;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maMatBang);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                mb = new MatBang();
                mb.setMaMatBang(rs.getString("MaMatBang"));
                mb.setTenMatBang(rs.getString("TenMatBang"));
                mb.setDienTich(rs.getDouble("DienTich"));
                mb.setGia(rs.getDouble("Gia"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return mb;
    }

    // Thêm mặt bằng mới
    public boolean insert(MatBang mb) {
        String sql = "INSERT INTO MatBang(MaMatBang, TenMatBang, DienTich, Gia) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, mb.getMaMatBang());
            ps.setString(2, mb.getTenMatBang());
            ps.setDouble(3, mb.getDienTich());
            ps.setDouble(4, mb.getGia());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Kiểm tra trùng mã mặt bằng
    public boolean checkDuplicate(String maMb) {
        String sql = "SELECT MaMatBang FROM MatBang WHERE MaMatBang = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maMb);
            ResultSet rs = ps.executeQuery();
            return rs.next(); // true nếu tồn tại

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Lấy tất cả mặt bằng
    public List<MatBang> selectAll() {
        List<MatBang> list = new ArrayList<>();
        String sql = "SELECT * FROM MatBang ORDER BY DienTich ASC";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                MatBang mb = new MatBang();
                mb.setMaMatBang(rs.getString("MaMatBang"));
                mb.setTenMatBang(rs.getString("TenMatBang"));
                mb.setDienTich(rs.getDouble("DienTich"));
                mb.setGia((long) rs.getDouble("Gia"));
                list.add(mb);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
