package com.can.domain.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateReplyDto {
    private int userId;
    private int postId;
    private String content;
    private String username;
    private Integer parent_reply_id;
}

