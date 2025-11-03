package com.example.demo.service;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.repository.ApplicationRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationRequestService {

    private final ApplicationRequestRepository applicationRequestRepository;

    public ApplicationRequestService(ApplicationRequestRepository applicationRequestRepository) {
        this.applicationRequestRepository = applicationRequestRepository;
    }

    public List<ApplicationRequest> getAllRequests() {
        return applicationRequestRepository.findAll();
    }

    public ApplicationRequest getRequestById(Long id) {
        Optional<ApplicationRequest> optional = applicationRequestRepository.findById(id);
        return optional.orElse(null);
    }

    public ApplicationRequest addRequest(ApplicationRequest request) {
        return applicationRequestRepository.save(request);
    }

    public ApplicationRequest updateRequest(Long id, ApplicationRequest updated) {
        ApplicationRequest existing = getRequestById(id);
        if (existing != null) {
            existing.setUserName(updated.getUserName());
            existing.setCourse(updated.getCourse());
            existing.setCommentary(updated.getCommentary());
            existing.setPhone(updated.getPhone());
            existing.setHandled(updated.isHandled());
            return applicationRequestRepository.save(existing);
        }
        return null;
    }

    public void deleteRequest(Long id) {
        applicationRequestRepository.deleteById(id);
    }
}
