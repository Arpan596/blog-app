package com.arpan.blog_app.services;

import com.arpan.blog_app.payloads.CommentsDto;

public interface CommentsService {
    // create
    CommentsDto createComment(CommentsDto commentsDto, Integer postId, Integer user_id);
    // update
    CommentsDto updateComment(CommentsDto commentsDto,Integer postId, Integer commentId);
    // delete
    void deleteComment(Integer postId,Integer commentId);

    // delete
}