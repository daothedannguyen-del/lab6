<%-- File: src/main/webapp/index.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    // Tự động điều hướng người dùng sang Servlet xử lý Lab 6
    response.sendRedirect(request.getContextPath() + "/lab6");
%>