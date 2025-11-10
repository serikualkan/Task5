package com.example.demo.dto;

import com.example.demo.entity.Courses;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseDto {
    private Long id;
    private String name;
    private String description;
    private double price;

    public static CourseDto toDto(Courses entity) {
        return new CourseDto(entity.getId(), entity.getName(), entity.getDescription(), entity.getPrice());
    }

    public static Courses toEntity(CourseDto dto) {
        Courses entity = new Courses();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setPrice(dto.getPrice());
        return entity;
    }
}
