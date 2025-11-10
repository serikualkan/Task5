package com.example.demo.service;

import com.example.demo.dto.CourseDto;
import com.example.demo.entity.Courses;
import com.example.demo.repository.CoursesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CoursesRepository repository;

    public List<CourseDto> getAll() {
        return repository.findAll().stream()
                .map(CourseDto::toDto)
                .collect(Collectors.toList());
    }

    public CourseDto getById(Long id) {
        Courses course = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        return CourseDto.toDto(course);
    }

    public CourseDto create(CourseDto dto) {
        Courses saved = repository.save(CourseDto.toEntity(dto));
        return CourseDto.toDto(saved);
    }

    public CourseDto update(Long id, CourseDto dto) {
        Courses existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        return CourseDto.toDto(repository.save(existing));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
