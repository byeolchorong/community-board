<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>게시글 수정</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
  <h1 class="mb-4">게시글 수정</h1>

  <form action="/boards/${board.id}" method="post">
    <input type="hidden" name="_method" value="put">

    <div class="mb-3">
      <label class="form-label">제목</label>
      <input type="text" name="title" class="form-control" value="${board.title}">
    </div>

    <div class="mb-3">
      <label class="form-label">작성자</label>
      <input type="text" name="writer" class="form-control" value="${board.writer}">
    </div>

    <div class="mb-3">
      <label class="form-label">내용</label>
      <textarea name="content" class="form-control" rows="5">${board.content}</textarea>
    </div>

    <button type="submit" class="btn btn-primary">수정</button>
    <a href="/boards/${board.id}" class="btn btn-secondary">취소</a>

  </form>
</div>
</body>
</html>