package com.byeolchorong.communityboard.controller;

import com.byeolchorong.communityboard.domain.Board;
import com.byeolchorong.communityboard.service.BoardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/boards")
public class BoardController {

  private final BoardService boardService;
  
  public BoardController(BoardService boardService) {
    this.boardService = boardService;
  }

  @GetMapping
  public String list(Model model) {
    List<Board> boards = boardService.findAll();
    model.addAttribute("boards", boards);
    return "boards";
  }
  
  @GetMapping("/create")
  public String createForm() {
    return "board-create";
  }
  @PostMapping
  public String create(Board board) {
    boardService.save(board);
    return "redirect:/boards";
  }
  
  @GetMapping("/{id}")
  public String details(@PathVariable long id, Model model) {
    Board board = boardService.findById(id);
    model.addAttribute("board", board);
    return "board-details";
  }
  
  @GetMapping("/{id}/edit")
  public String editForm(@PathVariable long id, Model model) {
    Board board = boardService.findById(id);
    model.addAttribute("board", board);
    return "board-edit";
  }
  @PutMapping("/{id}")
  public String update(@PathVariable Long id, Board board) {
    boardService.update(id, board);
    return "redirect:/boards/" + id;
  }

  @DeleteMapping("/{id}")
  public String delete(@PathVariable Long id) {
    boardService.deleteById(id);
    return "redirect:/boards";
  }
  
}
