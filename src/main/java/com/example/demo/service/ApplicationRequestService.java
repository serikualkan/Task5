package com.example.demo.service;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.entity.Operators;
import com.example.demo.repository.ApplicationRequestRepository;
import com.example.demo.repository.OperatorsRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationRequestService {

    private final ApplicationRequestRepository requestRepository;
    private final OperatorsRepository operatorsRepository;

    public void assignOperators(Long requestId, List<Long> operatorIds) {
        ApplicationRequest request = requestRepository.findById(requestId).orElseThrow();
        List<Operators> operators = operatorsRepository.findAllById(operatorIds);
        request.setOperators(operators);
        request.setHandled(true);
        requestRepository.save(request);
    }
}
