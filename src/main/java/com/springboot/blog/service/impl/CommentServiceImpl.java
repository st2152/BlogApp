package com.springboot.blog.service.impl;

import com.springboot.blog.entity.Comment;
import com.springboot.blog.entity.Post;
import com.springboot.blog.exceptions.BlogAPIException;
import com.springboot.blog.exceptions.ResourceNotFounException;
import com.springboot.blog.payload.CommentDto;
import com.springboot.blog.repository.CommentRepository;
import com.springboot.blog.repository.PostRepository;
import com.springboot.blog.service.CommentService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    private CommentRepository commentRepository;
    private PostRepository postRepository;

    private ModelMapper modelMapper;


    public CommentServiceImpl(CommentRepository commentRepository, PostRepository postRepository, ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
        this.postRepository = postRepository;
        this.commentRepository = commentRepository;
    }


     @Override
    public CommentDto createComment(long postId, CommentDto commentDto) {
        // convert DTO to entity
         Comment comment = mapToEntity(commentDto);

         // retrieve post entity by id
        Post post = postRepository.findById(postId).orElseThrow(
                () -> new ResourceNotFounException("Post", "id", postId));

        // set post to comment entity
        comment.setPost(post);

        // save comment entity to database
        Comment newComment = commentRepository.save(comment);
        return mapToDTO(newComment);
    }

    @Override
    public List<CommentDto> getCommentsByPostId(long postId) {

        // retrieve comments by postId
         List<Comment> comments = commentRepository.findByPostId(postId);

         // convert list of comment entities to list of comment DTOs
         List<CommentDto> commentDtos = comments.stream().map(comment -> mapToDTO(comment)).toList();
        return commentDtos;
    }

    @Override
    public CommentDto getCommentId(long postId, long commentId) {

            // retrieve post entity by id
            Post post = postRepository.findById(postId).orElseThrow(
                    () -> new ResourceNotFounException("Post", "id", postId));
            // retrieve comment by id
            Comment comment = commentRepository.findById(commentId).orElseThrow(
                    () -> new ResourceNotFounException("Comment", "id", commentId));

                // check if comment belongs to post
                if(!comment.getPost().getId().equals(post.getId())){
                    throw new BlogAPIException(HttpStatus.BAD_REQUEST , "Comment does not belong to post id " + postId);
                }

        return mapToDTO(comment);
    }

    @Override
    public CommentDto updateComment(long postId, long commentId, CommentDto commentRequest) {
        // retrieve post entity by id
        Post post = postRepository.findById(postId).orElseThrow(
                () -> new ResourceNotFounException("Post", "id", postId));
        // retrieve comment by id
        Comment comment = commentRepository.findById(commentId).orElseThrow(() -> new ResourceNotFounException("Comment", "id", commentId));

        // check if comment belongs to post
        if (!comment.getPost().getId().equals(post.getId())) {
            throw new BlogAPIException(HttpStatus.BAD_REQUEST, "does not belong to post id " + postId);

        }
        comment.setName(commentRequest.getName());
        comment.setEmail(commentRequest.getEmail());
        comment.setBody(commentRequest.getBody());
        Comment updatedComment = commentRepository.save(comment);
        // convert entity to DTO
        return mapToDTO(updatedComment);

    }

    @Override
    public void deleteComment(long postId, long commentId) {
        // retrieve post entity by id
        Post post = postRepository.findById(postId).orElseThrow(
                () -> new ResourceNotFounException("Post", "id", postId));
        // retrieve comment by id
        Comment comment = commentRepository.findById(commentId).orElseThrow(() -> new ResourceNotFounException("Comment", "id", commentId));

        // check if comment belongs to post
        if (!comment.getPost().getId().equals(post.getId())) {
            throw new BlogAPIException(HttpStatus.BAD_REQUEST, "Comment does not belong to post id " + postId);

        }

        // delete comment
        commentRepository.delete(comment);

    }


    private CommentDto mapToDTO(Comment comment){
        CommentDto commentDto = modelMapper.map(comment, CommentDto.class);
//        CommentDto commentDto = new CommentDto();
//        commentDto.setId(comment.getId());
//        commentDto.setName(comment.getName());
//        commentDto.setEmail(comment.getEmail());
//        commentDto.setBody(comment.getBody());
        return commentDto;
    }

     private Comment mapToEntity(CommentDto commentDto){
            Comment comment = modelMapper.map(commentDto, Comment.class);
//        Comment comment = new Comment();
//        comment.setName(commentDto.getName());
//        comment.setEmail(commentDto.getEmail());
//        comment.setBody(commentDto.getBody());
        return comment;
    }
}
