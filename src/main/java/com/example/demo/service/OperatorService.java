package com.example.demo.service;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.entity.Operators;
import com.example.demo.repository.ApplicationRequestRepository;
import com.example.demo.repository.OperatorsRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OperatorService {

    private final OperatorsRepository operatorsRepository;
    private final ApplicationRequestRepository applicationRequestRepository;

    public OperatorService(OperatorsRepository operatorsRepository,
                           ApplicationRequestRepository applicationRequestRepository) {
        this.operatorsRepository = operatorsRepository;
        this.applicationRequestRepository = applicationRequestRepository;
    }

    public List<Operators> getAllOperators() {
        return operatorsRepository.findAll();
    }

    public Operators addOperator(Operators operator) {
        return operatorsRepository.save(operator);
    }

    public ApplicationRequest assignToRequest(Long operatorId, Long requestId) {
        Optional<Operators> operatorOpt = operatorsRepository.findById(operatorId);
        Optional<ApplicationRequest> requestOpt = applicationRequestRepository.findById(requestId);

        if (operatorOpt.isPresent() && requestOpt.isPresent()) {
            ApplicationRequest request = requestOpt.get();
            Operators operator = operatorOpt.get();

            request.setHandled(true); // например, оператор обработал заявку
            return applicationRequestRepository.save(request);
        }
        return null;
    }
}
