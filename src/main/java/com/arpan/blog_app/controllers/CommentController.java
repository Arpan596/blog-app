package com.arpan.blog_app.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arpan.blog_app.payloads.ApiResponse;
import com.arpan.blog_app.payloads.CommentsDto;
import com.arpan.blog_app.services.CommentsService;

@RestController
@RequestMapping("/api/")
public class CommentController {
    @Autowired
    private CommentsService commentsService;

    @PostMapping("/post/{postId}/user/{user_id}/comments")
    public ResponseEntity<CommentsDto> createComment(
        @RequestBody CommentsDto commentsDto,
        @PathVariable Integer postId, 
        @PathVariable Integer user_id ){

        CommentsDto createdComment = this.commentsService.createComment(commentsDto, postId, user_id);
        return new ResponseEntity<CommentsDto>(createdComment, HttpStatus.CREATED);

    }

    @PutMapping("/post/{postId}/comments/{commentId}")
    public ResponseEntity<CommentsDto> updateComment(@RequestBody CommentsDto commentsDto,@PathVariable Integer postId, @PathVariable Integer commentId){
        CommentsDto updateComments = this.commentsService.updateComment(commentsDto, postId, commentId);
        return new ResponseEntity<CommentsDto>(updateComments, HttpStatus.OK);
    }

    @DeleteMapping("/post/{postId}/comments/{commentId}")
    public ResponseEntity<ApiResponse> deleteComment(@PathVariable Integer postId, @PathVariable Integer commentId){
        this.commentsService.deleteComment(postId,commentId);
        return new ResponseEntity<ApiResponse>(new ApiResponse("comment deleted successfully with commentID: "+commentId, true), HttpStatus.OK);
    }

}

    

