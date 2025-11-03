package com.example.demo.rest;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.service.ApplicationRequestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class ApplicationRequestRestController {

    private final ApplicationRequestService applicationRequestService;

    public ApplicationRequestRestController(ApplicationRequestService applicationRequestService) {
        this.applicationRequestService = applicationRequestService;
    }

    @GetMapping
    public List<ApplicationRequest> getAllRequests() {
        return applicationRequestService.getAllRequests();
    }

    @GetMapping("/{id}")
    public ApplicationRequest getRequestById(@PathVariable Long id) {
        return applicationRequestService.getRequestById(id);
    }

    @PostMapping
    public ApplicationRequest addRequest(@RequestBody ApplicationRequest request) {
        return applicationRequestService.addRequest(request);
    }

    @PutMapping("/{id}")
    public ApplicationRequest updateRequest(@PathVariable Long id, @RequestBody ApplicationRequest updated) {
        return applicationRequestService.updateRequest(id, updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRequest(@PathVariable Long id) {
        applicationRequestService.deleteRequest(id);
        return ResponseEntity.ok("Request deleted successfully");
    }
}
