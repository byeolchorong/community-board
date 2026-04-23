package com.byeolchorong.communityboard.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Getter
@Setter

public class Board {
  @Id
  @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
  
  private Long id;
  
  @Column(nullable = false, length = 255)
  private String title;
  
  @Column(nullable = false, columnDefinition = "TEXT")
  private String content;
  
  @Column(nullable = false, length = 100)
  private String writer;

  @Column(name = "created_at", insertable = false, updatable = false)
  private LocalDateTime createdAt;

  public String getFormattedCreatedAt() {
    if (createdAt == null) {
      return "";
    }
    return createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
  }
}
