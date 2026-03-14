package com.examplemini_udemy.mini_udemy_backend.dto;

import lombok.Data;

@Data
public class CourseDTO {
    private Long id;
    private String title;
    private String description;
    private String category;
    private Double price;
    private String imageUrl;
    private String level;
    private String instructorName; // sirf name dikhana hai
}
