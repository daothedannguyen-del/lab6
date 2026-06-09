<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>FPT Polytechnic - Lab 6</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-4">
    <h2 class="text-center text-primary mb-4">HỆ THỐNG QUẢN LÝ VIDEO GIẢI TRÍ (LAB 6)</h2>
    
    <div class="card mb-4 shadow-sm">
        <div class="card-body d-flex flex-wrap gap-2 justify-content-center">
            <a href="lab6?action=bai2_1" class="btn btn-outline-secondary btn-sm">Bài 2.1 (Theo User)</a>
            <a href="lab6?action=bai2_2" class="btn btn-outline-secondary btn-sm">Bài 2.2 (Theo Keyword)</a>
            <a href="lab6?action=bai2_3" class="btn btn-outline-secondary btn-sm">Bài 2.3 (Ai thích Video?)</a>
            <a href="lab6?action=bai2_4" class="btn btn-outline-secondary btn-sm">Bài 2.4 (Is Empty)</a>
            <a href="lab6?action=bai2_5" class="btn btn-outline-secondary btn-sm">Bài 2.5 (Thống kê JPQL)</a>
            <a href="lab6?action=bai3_1" class="btn btn-outline-success btn-sm">Bài 3.1 (@Named Keyword)</a>
            <a href="lab6?action=bai3_3" class="btn btn-outline-success btn-sm">Bài 3.3 (Khoảng Ngày)</a>
            <a href="lab6?action=bai3_4" class="btn btn-outline-success btn-sm">Bài 3.4 (Chọn Tháng)</a>
            <a href="lab6?action=bai4_1" class="btn btn-outline-danger btn-sm">Bài 4.1 (Native Random 10)</a>
            <a href="lab6?action=bai4_2" class="btn btn-outline-danger btn-sm">Bài 4.2 (Stored Proc Năm)</a>
        </div>
    </div>

    <div class="card mb-4 p-3 shadow-sm">
        <c:if test="${param.action == 'bai2_1' || param.action == null}">
            <form action="lab6" method="get" class="row g-3 align-items-center">
                <input type="hidden" name="action" value="bai2_1">
                <div class="col-auto"><label class="form-label font-weight-bold">Nhập Username:</label></div>
                <div class="col-auto"><input type="text" name="username" class="form-world form-control" value="${param.username}"></div>
                <div class="col-auto"><button type="submit" class="btn btn-primary">Tìm kiếm</button></div>
            </form>
            <div class="mt-2 text-muted">Thông tin User tìm được: <strong>${user.fullname}</strong> - ${user.email}</div>
        </c:if>

        <c:if test="${param.action == 'bai2_2' || param.action == 'bai3_1'}">
            <form action="lab6" method="get" class="row g-3 align-items-center">
                <input type="hidden" name="action" value="${param.action}">
                <div class="col-auto"><label>Từ khóa tiêu đề video:</label></div>
                <div class="col-auto"><input type="text" name="keyword" class="form-control" value="${param.keyword}"></div>
                <div class="col-auto"><button type="submit" class="btn btn-success">Tìm kiếm</button></div>
            </form>
        </c:if>

        <c:if test="${param.action == 'bai2_3'}">
            <form action="lab6" method="get" class="row g-3 align-items-center">
                <input type="hidden" name="action" value="bai2_3">
                <div class="col-auto"><label>Nhập Mã Video ID:</label></div>
                <div class="col-auto"><input type="text" name="videoId" class="form-control" value="${param.videoId}"></div>
                <div class="col-auto"><button type="submit" class="btn btn-primary">Tìm kiếm</button></div>
            </form>
        </c:if>

        <c:if test="${param.action == 'bai2_4'}">
            <div class="d-flex gap-4">
                <a href="lab6?action=bai2_4&favorite=true" class="btn btn-info">Đã được yêu thích</a>
                <a href="lab6?action=bai2_4&favorite=false" class="btn btn-warning">Chưa từng được yêu thích</a>
            </div>
        </c:if>

        <c:if test="${param.action == 'bai3_3'}">
            <form action="lab6" method="get" class="row g-3 align-items-center">
                <input type="hidden" name="action" value="bai3_3">
                <div class="col-auto"><label>Từ ngày:</label></div>
                <div class="col-auto"><input type="date" name="minDate" class="form-control" value="${param.minDate}"></div>
                <div class="col-auto"><label>Đến ngày:</label></div>
                <div class="col-auto"><input type="date" name="maxDate" class="form-control" value="${param.maxDate}"></div>
                <div class="col-auto"><button type="submit" class="btn btn-success">Lọc Dữ Liệu</button></div>
            </form>
            <div class="text-danger">${error}</div>
        </c:if>

        <c:if test="${param.action == 'bai3_4'}">
            <form action="lab6" method="get">
                <input type="hidden" name="action" value="bai3_4">
                <label class="d-block mb-2">Chọn các tháng:</label>
                <div class="d-flex flex-wrap gap-3 mb-3">
                    <c:forEach var="m" begin="1" end="12">
                        <label><input type="checkbox" name="month" value="${m}"> Tháng ${m}</label>
                    </c:forEach>
                </div>
                <button type="submit" class="btn btn-success">Lọc Theo Tháng</button>
            </form>
        </c:if>

        <c:if test="${param.action == 'bai4_2'}">
            <form action="lab6" method="get" class="row g-3 align-items-center">
                <input type="hidden" name="action" value="bai4_2">
                <div class="col-auto"><label>Nhập năm cần thống kê:</label></div>
                <div class="col-auto"><input type="number" name="year" class="form-control" value="${param.year != null ? param.year : '2026'}"></div>
                <div class="col-auto"><button type="submit" class="btn btn-danger">Chạy Procedure</button></div>
            </form>
        </c:if>
    </div>

    <div class="card shadow-sm p-3">
        <h5 class="text-secondary border-bottom pb-2">Bảng hiển thị kết quả truy vấn</h5>
        
        <c:if test="${not empty videos}">
            <table class="table table-striped table-hover mt-2">
                <thead class="table-dark">
                    <tr><th>Mã Video</th><th>Tiêu đề</th><th>Lượt xem</th><th>Trạng thái</th></tr>
                </thead>
                <tbody>
                    <c:forEach var="v" items="${videos}">
                        <tr><td>${v.id}</td><td>${v.title}</td><td>${v.views}</td><td>${v.active ? 'Hoạt động' : 'Khóa'}</td></tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>

        <c:if test="${not empty favorites}">
            <table class="table table-striped table-hover mt-2">
                <thead class="table-primary">
                    <tr><th>Mã Video</th><th>Tiêu đề Video</th><th>Ngày thích</th></tr>
                </thead>
                <tbody>
                    <c:forEach var="f" items="${favorites}">
                        <tr><td>${f.video.id}</td><td>${f.video.title}</td><td>${f.likeDate}</td></tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>

        <c:if test="${not empty users}">
            <table class="table table-striped table-hover mt-2">
                <thead class="table-warning">
                    <tr><th>Tài khoản</th><th>Họ và tên</th><th>Email</th><th>Vai trò</th></tr>
                </thead>
                <tbody>
                    <c:forEach var="u" items="${users}">
                        <tr><td>${u.id}</td><td>${u.fullname}</td><td>${u.email}</td><td>${u.admin ? 'Quản trị' : 'Người dùng'}</td></tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>

        <c:if test="${not empty reports}">
            <table class="table table-striped table-hover mt-2">
                <thead class="table-danger">
                    <tr><th>Tiêu đề (Group)</th><th>Số lượt thích</th><th>Mới nhất</th><th>Cũ nhất</th></tr>
                </thead>
                <tbody>
                    <c:forEach var="r" items="${reports}">
                        <tr><td>${r.group}</td><td>${r.likes}</td><td>${r.newest}</td><td>${r.oldest}</td></tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>

        <c:if test="${empty videos && empty favorites && empty users && empty reports}">
            <div class="alert alert-light text-center py-4">Không có dữ liệu hoặc bạn chưa thực hiện thao tác tìm kiếm nào.</div>
        </c:if>
    </div>
</div>
</body>
</html>