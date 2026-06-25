package com.hicc.board.controller;

import com.hicc.board.service.BoardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BoardService.PostNotFoundException.class)
    public ResponseEntity<?> handlePostNotFound() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status_code", 404);
        result.put("error", "POST_NOT_FOUND");
        result.put("message", "존재하지 않는 게시글입니다.");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
    }
}
