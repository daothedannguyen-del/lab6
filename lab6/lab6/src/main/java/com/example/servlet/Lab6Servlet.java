package com.example.servlet;

import com.example.entity.*;
import com.example.utils.XJpa;

import javax.persistence.EntityManager;
import javax.persistence.StoredProcedureQuery;
import javax.persistence.TypedQuery;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebServlet("/lab6")
public class Lab6Servlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        EntityManager em = XJpa.getEntityManager();
        
        try {
            if (action == null) {
                action = "bai2_1"; // Chạy mặc định bài 2.1
            }

            switch (action) {
                case "bai2_1": { // 1. Tìm các video yêu thích theo người sử dụng [cite: 140]
                    String username = req.getParameter("username"); // [cite: 146]
                    if (username != null && !username.trim().isEmpty()) {
                        User user = em.find(User.class, username); // [cite: 150]
                        if (user != null) {
                            req.setAttribute("user", user); // [cite: 151]
                            req.setAttribute("favorites", user.getFavorites()); // [cite: 150, 152]
                        }
                    }
                    break;
                }
                case "bai2_2": { // 2. Tìm video được thích có title chứa từ khóa [cite: 153]
                    String keyword = req.getParameter("keyword"); // [cite: 158]
                    if (keyword != null) {
                        String jpql = "SELECT DISTINCT o.video FROM Favorite o WHERE o.video.title LIKE :keyword"; // [cite: 159]
                        TypedQuery<Video> query = em.createQuery(jpql, Video.class); // [cite: 160]
                        query.setParameter("keyword", "%" + keyword + "%"); // [cite: 161]
                        req.setAttribute("videos", query.getResultList()); // [cite: 162, 163]
                    }
                    break;
                }
                case "bai2_3": { // 3. Tìm người sử dụng thích video [cite: 164]
                    String videoId = req.getParameter("videoId"); // [cite: 172]
                    if (videoId != null && !videoId.trim().isEmpty()) {
                        String jpql = "SELECT o.user FROM Favorite o WHERE o.video.id = :vid"; // [cite: 173]
                        TypedQuery<User> query = em.createQuery(jpql, User.class); // [cite: 173]
                        query.setParameter("vid", videoId); // [cite: 173]
                        req.setAttribute("users", query.getResultList()); // [cite: 174, 175]
                    }
                    break;
                }
                case "bai2_4": { // 4. Hiển thị tất cả các video không có hoặc có yêu thích [cite: 176]
                    String favParam = req.getParameter("favorite");
                    boolean favorite = favParam != null && Boolean.parseBoolean(favParam); // [cite: 182]
                    String jpql = favorite 
                        ? "SELECT o FROM Video o WHERE o.favorites IS NOT EMPTY" // [cite: 185]
                        : "SELECT o FROM Video o WHERE o.favorites IS EMPTY"; // [cite: 183]
                    TypedQuery<Video> query = em.createQuery(jpql, Video.class); // [cite: 186]
                    req.setAttribute("videos", query.getResultList()); // [cite: 186, 187]
                    break;
                }
                case "bai2_5": { // 5. Tổng hợp số lượt thích từng video [cite: 188]
                    String jpql = "SELECT new com.example.entity.Report(o.video.title, count(o), max(o.likeDate), min(o.likeDate)) " // [cite: 190, 211, 212]
                                + " FROM Favorite o GROUP BY o.video.title"; // [cite: 213, 215]
                    TypedQuery<Report> query = em.createQuery(jpql, Report.class); // [cite: 216]
                    req.setAttribute("reports", query.getResultList()); // [cite: 216]
                    break;
                }
                case "bai3_1": { // Tìm kiếm bằng @NamedQuery theo từ khóa [cite: 219]
                    String keyword = req.getParameter("keyword"); // [cite: 282]
                    if (keyword != null) {
                        TypedQuery<Video> query = em.createNamedQuery("Video.findByKeyword", Video.class); // [cite: 283]
                        query.setParameter("keyword", "%" + keyword + "%"); // [cite: 284]
                        req.setAttribute("videos", query.getResultList()); // [cite: 285, 286]
                    }
                    break;
                }
                case "bai3_2": { // Tìm video yêu thích theo user id bằng @NamedQuery [cite: 226]
                    String username = req.getParameter("username");
                    if (username != null) {
                        TypedQuery<Video> query = em.createNamedQuery("Video.findByUser", Video.class);
                        query.setParameter("id", username);
                        req.setAttribute("videos", query.getResultList());
                    }
                    break;
                }
                case "bai3_3": { // Tìm video thích trong khoảng thời gian [cite: 230]
                    try {
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                        Date min = sdf.parse(req.getParameter("minDate"));
                        Date max = sdf.parse(req.getParameter("maxDate"));
                        TypedQuery<Video> query = em.createNamedQuery("Video.findInRange", Video.class);
                        query.setParameter("min", min);
                        query.setParameter("max", max);
                        req.setAttribute("videos", query.getResultList());
                    } catch (Exception e) {
                        req.setAttribute("error", "Vui lòng nhập đúng định dạng ngày yyyy-MM-dd");
                    }
                    break;
                }
                case "bai3_4": { // Tìm video được thích trong các tháng (Danh sách lựa chọn) [cite: 234]
                    String[] values = req.getParameterValues("month"); // [cite: 289]
                    if (values != null && values.length > 0) {
                        List<Integer> months = new ArrayList<>(); // [cite: 290]
                        for (String m : values) {
                            months.add(Integer.valueOf(m)); // [cite: 290, 292]
                        }
                        TypedQuery<Video> query = em.createNamedQuery("Video.findInMonths", Video.class); // [cite: 296]
                        query.setParameter("months", months); // [cite: 297]
                        req.setAttribute("videos", query.getResultList()); // [cite: 297, 298]
                    }
                    break;
                }
                case "bai4_1": { // 10 video ngẫu nhiên sử dụng Native SQL [cite: 302]
                    List<Video> list = em.createNamedQuery("Report.random10", Video.class).getResultList(); // [cite: 311, 312]
                    req.setAttribute("videos", list);
                    break;
                }
                case "bai4_2": { // Tổng hợp số lượt thích theo năm sử dụng Stored Procedure [cite: 313, 314]
                    String yearParam = req.getParameter("year"); // [cite: 346]
                    if (yearParam != null && !yearParam.trim().isEmpty()) {
                        Integer year = Integer.valueOf(yearParam); // [cite: 346]
                        StoredProcedureQuery query = em.createStoredProcedureQuery("Report.favoriteByYear", Report.class); // [cite: 347, 351]
                        query.setParameter("Year", year); // [cite: 352]
                        req.setAttribute("reports", query.getResultList());
                    }
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        
        // Đẩy toàn bộ kết quả lên một file giao diện duy nhất để dễ theo dõi
        req.getRequestDispatcher("/views/lab6.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}