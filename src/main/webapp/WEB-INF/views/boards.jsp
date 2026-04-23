<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>게시판</title>

  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container mt-4">

  <h1 class="mb-4">게시글 목록</h1>

  <a href="/boards/create" class="btn btn-primary mb-3">등록</a>

  <table class="table table-striped table-hover">
    <thead class="table-light">
    <tr>
      <th>번호</th>
      <th>제목</th>
      <th>작성자</th>
      <th>작성일</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="board" items="${boards}" varStatus="status">
      <tr>
        <td>${status.index + 1}</td>
        <td>
          <a href="/boards/${board.id}" class="text-decoration-none">
              ${board.title}
          </a>
        </td>
        <td>${board.writer}</td>
        <td>${board.formattedCreatedAt}</td>
      </tr>
    </c:forEach>
    </tbody>
  </table>

</div>

</body>
</html>