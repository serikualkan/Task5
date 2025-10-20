package com.example.demo;

import com.example.demo.entity.Courses;
import com.example.demo.repository.CoursesRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(CoursesRepository coursesRepository) {
        return args -> {
            if (coursesRepository.count() == 0) { // чтобы не дублировать при каждом запуске
                coursesRepository.save(new Courses(null, "Java Backend", "Learn Spring Boot, JPA and REST APIs", 40000));
                coursesRepository.save(new Courses(null, "Python Data Science", "Learn Pandas, Numpy and Machine Learning", 50000));
                coursesRepository.save(new Courses(null, "Frontend Development", "HTML, CSS, JavaScript, React", 45000));
            }
        };
    }
}
