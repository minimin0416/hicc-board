package com.hicc.board.repository;

import com.hicc.board.entity.Comment;
import com.hicc.board.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPost(Post post);
}