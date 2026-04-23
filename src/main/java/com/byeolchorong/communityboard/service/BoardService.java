package com.byeolchorong.communityboard.service;

import com.byeolchorong.communityboard.domain.Board;
import com.byeolchorong.communityboard.repository.BoardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoardService {
  private final BoardRepository boardRepository;

  public BoardService(BoardRepository boardRepository) {
    this.boardRepository = boardRepository;
  }
  
  public Board save(Board board) {
    return boardRepository.save(board);
  }
  
  public List<Board> findAll() {
    return boardRepository.findAllByOrderByCreatedAtDesc();
  }
  
  public Board findById(Long id) {
    return boardRepository.findById(id).orElse(null);
  }
  
  public Board update(Long id, Board board) {
    Board findBoard = boardRepository.findById(id).orElse(null);
    
    if (findBoard == null) {
      return null;
    }
    
    findBoard.setTitle(board.getTitle());
    findBoard.setContent(board.getContent());
    findBoard.setWriter(board.getWriter());

    return boardRepository.save(findBoard);
  }
  
  public void deleteById(Long id) {
    boardRepository.deleteById(id);
  }
}
