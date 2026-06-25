package com.hicc.board.service;

import com.hicc.board.entity.Comment;
import com.hicc.board.entity.Post;
import com.hicc.board.repository.CommentRepository;
import com.hicc.board.repository.PostRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BoardService {

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;

    public BoardService(PostRepository postRepository, CommentRepository commentRepository) {
        this.postRepository = postRepository;
        this.commentRepository = commentRepository;
    }

    // 게시글 전체 조회
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    // 게시글 작성
    public void createPost(String title, String content) {
        Post post = new Post(title, content);
        postRepository.save(post);
    }

    // 게시글 개별 조회
    public Post getPost(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException());
    }

    // 댓글 조회
    public List<Comment> getComments(Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new PostNotFoundException());
        return commentRepository.findByPost(post);
    }

    // 댓글 작성
    public void createComment(Long postId, String content) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new PostNotFoundException());
        commentRepository.save(new Comment(content, post));
    }

    // 게시글 없을 때 예외
    public static class PostNotFoundException extends RuntimeException {
        public PostNotFoundException() {
            super("존재하지 않는 게시글입니다.");
        }
    }
}