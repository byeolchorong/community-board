package com.byeolchorong.communityboard.repository;

import com.byeolchorong.communityboard.domain.Board;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BoardRepository extends JpaRepository<Board, Long> {
  List<Board> findAllByOrderByCreatedAtDesc();
}
