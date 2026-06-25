package com.hicc.board.controller;

import com.hicc.board.entity.Comment;
import com.hicc.board.entity.Post;
import com.hicc.board.service.BoardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

@RestController
@RequestMapping("/api")
public class BoardController {

    private final BoardService boardService;

    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    // 1. 게시글 전체 조회
    @GetMapping("/posts")
    public ResponseEntity<?> getAllPosts() {
        List<Post> posts = boardService.getAllPosts();
        List<Map<String, Object>> result = posts.stream().map(post -> {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("id", post.getId());
            map.put("title", post.getTitle());
            map.put("content", post.getContent());
            map.put("create_date", post.getCreateDate());
            return map;
        }).toList();
        return ResponseEntity.ok(Map.of("posts", result));
    }

    // 2. 게시글 작성
    @PostMapping("/posts")
    public ResponseEntity<?> createPost(@RequestBody Map<String, String> body) {
        boardService.createPost(body.get("title"), body.get("content"));
        return ResponseEntity.ok(Map.of("message", "성공적으로 등록됐습니다."));
    }

    // 3. 게시글 개별 조회
    @GetMapping("/posts/{postId}")
    public ResponseEntity<?> getPost(@PathVariable Long postId) {
        Post post = boardService.getPost(postId);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("id", post.getId());
        result.put("title", post.getTitle());
        result.put("content", post.getContent());
        result.put("create_date", post.getCreateDate());
        return ResponseEntity.ok(result);
    }

    // 4. 댓글 조회
    @GetMapping("/posts/{postId}/comment")
    public ResponseEntity<?> getComments(@PathVariable Long postId) {
        List<Comment> comments = boardService.getComments(postId);
        List<Map<String, Object>> result = comments.stream().map(comment -> {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("id", comment.getId());
            map.put("content", comment.getContent());
            map.put("create_date", comment.getCreateDate());
            map.put("post", comment.getPost().getId());
            return map;
        }).toList();
        return ResponseEntity.ok(Map.of("comments", result));
    }

    // 5. 댓글 작성
    @PostMapping("/posts/{postId}/comment")
    public ResponseEntity<?> createComment(@PathVariable Long postId,
                                           @RequestBody Map<String, String> body) {
        boardService.createComment(postId, body.get("content"));
        return ResponseEntity.ok(Map.of("message", "성공적으로 등록됐습니다."));
    }
}