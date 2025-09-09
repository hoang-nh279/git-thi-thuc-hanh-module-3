package controller;

import DAO.MatBangDAO;
import model.MatBang;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

@WebServlet("/matbang")
public class MatBangServlet extends HttpServlet {
    private MatBangDAO dao;
    private MatBangDAO matBangDAO = new MatBangDAO();


    @Override
    public void init() {
        dao = new MatBangDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String loaiVp = req.getParameter("loai_vp");
        String giaStr = req.getParameter("gia");
        String tangStr = req.getParameter("tang");

        Double gia = (giaStr != null && !giaStr.isEmpty()) ? Double.parseDouble(giaStr) : null;
        Integer tang = (tangStr != null && !tangStr.isEmpty()) ? Integer.parseInt(tangStr) : null;
        List<MatBang> list1 = dao.search(loaiVp, gia, tang);
        req.setAttribute("list", list1);

        RequestDispatcher rd1 = req.getRequestDispatcher("list.jsp");
        rd1.forward(req, resp);

        List<MatBang> list = dao.selectAll();
        req.setAttribute("list", list);
        RequestDispatcher rd = req.getRequestDispatcher("list.jsp");
        rd.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String maMb = req.getParameter("maMb");
        double dienTich = Double.parseDouble(req.getParameter("dienTich"));
        String trangThai = req.getParameter("trangThai");
        int tang = Integer.parseInt(req.getParameter("tang"));
        String loaiVp = req.getParameter("loaiVp");
        String moTa = req.getParameter("moTa");
        double gia = Double.parseDouble(req.getParameter("gia"));
        String startDateStr = req.getParameter("startDate");
        String endDateStr = req.getParameter("endDate");
        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            String maMatBang = req.getParameter("maMatBang");
            if (maMatBang != null && !maMatBang.isEmpty()) {
                boolean result = matBangDAO.deleteMatBang(maMatBang);
                if (result) {
                    req.setAttribute("message", "Xóa thành công mặt bằng!");
                } else {
                    req.setAttribute("message", "Xóa thất bại. Vui lòng thử lại!");
                }
            }
            resp.sendRedirect("danhSachMatBang.jsp");
        }

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date startDate = sdf.parse(startDateStr);
            Date endDate = sdf.parse(endDateStr);

            // Kiểm tra trùng mã mặt bằng
            if (dao.checkDuplicate(maMb)) {
                req.setAttribute("error", "Mặt bằng vừa thêm đã tồn tại");
                req.getRequestDispatcher("error.jsp").forward(req, resp);
                return;
            }

            // Kiểm tra ngày (>= 6 tháng)
            Calendar cal = Calendar.getInstance();
            cal.setTime(startDate);
            cal.add(Calendar.MONTH, 6);
            if (endDate.before(cal.getTime())) {
                req.setAttribute("error", "Ngày kết thúc phải lớn hơn ngày bắt đầu ít nhất 6 tháng");
                req.getRequestDispatcher("error.jsp").forward(req, resp);
                return;
            }

            MatBang mb = new MatBang(maMb, dienTich, trangThai, tang, loaiVp, moTa, gia, startDate, endDate);
            dao.insert(mb);
            resp.sendRedirect("matbang");

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Lỗi xử lý dữ liệu");
            req.getRequestDispatcher("error.jsp").forward(req, resp);
        }
    }


}
