# Community Board

## 소개

게시글의 등록, 조회, 수정, 삭제(CRUD) 기능을 구현한 기본 게시판 프로젝트입니다.
Spring MVC 구조(Controller → Service → Repository)의 흐름을 이해하는 것을 목표로 제작했습니다.

---

## 기술 스택

* Backend: Java 17, Spring Boot
* Database: MySQL
* Frontend: JSP, Bootstrap

---

## 주요 기능

* 게시글 등록
* 게시글 목록 조회 (최신순 정렬)
* 게시글 상세 조회
* 게시글 수정 (PUT 방식)
* 게시글 삭제 (DELETE 방식)

---

## API 설계

| 기능    | Method | URL          |
| ----- | ------ | ------------ |
| 목록 조회 | GET    | /boards      |
| 상세 조회 | GET    | /boards/{id} |
| 등록    | POST   | /boards      |
| 수정    | PUT    | /boards/{id} |
| 삭제    | DELETE | /boards/{id} |

※ JSP 기반 화면 이동을 위해 `/boards/create`, `/boards/{id}/edit` URL을 추가로 사용

---

## 핵심 구현 포인트

* Controller → Service → Repository 구조 분리
* RESTful API 설계 적용 (POST / PUT / DELETE)
* HiddenHttpMethodFilter를 활용한 PUT/DELETE 처리
* LocalDateTime → 문자열 포맷 변환 (DateTimeFormatter 사용)
* 최신 게시글 기준 정렬 처리

---

## 데이터 구조

```java
public class Board {
  private Long id;
  private String title;
  private String content;
  private String writer;
  private LocalDateTime createdAt;
}
```

---

## DB 구조

```sql
CREATE TABLE board (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    writer VARCHAR(100) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);
```
