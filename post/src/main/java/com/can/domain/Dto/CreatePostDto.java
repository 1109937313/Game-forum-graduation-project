package com.can.domain.Dto;

import lombok.Data;

@Data
public class CreatePostDto {
    private int sectionId;
    private String title;
    private String content;
    private String username;
}
