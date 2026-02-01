package com.arpan.blog_app.payloads;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CommentsDto {
    private Integer commentId;

    @NotBlank(message = "Content must not be blank")
    private String content;   
}
