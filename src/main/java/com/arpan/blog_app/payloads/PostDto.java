package com.arpan.blog_app.payloads;

import java.sql.Date;
import java.util.HashSet;
import java.util.Set;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PostDto {

    private Integer postId;
    
    private String title;

    private String content;

    private String imageName="default.img";
    
    private Date addedDateTime;

    private CategoryDto category;

    private UserDto user;

    private Set<CommentsDto> comments = new HashSet<>();

}
