<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>게시글 상세</title>

  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body>

<div class="container mt-4">

  <h1 class="mb-4">게시글 상세</h1>

  <div class="mb-3">
    <strong>제목:</strong> ${board.title}
  </div>

  <div class="mb-3">
    <strong>작성자:</strong> ${board.writer}
  </div>

  <div class="mb-4">
    <strong>내용:</strong>
    <p>${board.content}</p>
  </div>

<a href="/boards/${board.id}/edit" class="btn btn-primary">수정</a>

<form action="/boards/${board.id}" method="post" style="display:inline;">
  <input type="hidden" name="_method" value="delete">
  <button type="submit" class="btn btn-danger">삭제</button>
</form>

<a href="/boards" class="btn btn-secondary">목록</a>

</body>
</html>