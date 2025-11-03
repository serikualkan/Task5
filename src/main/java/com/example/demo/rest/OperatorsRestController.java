package com.example.demo.rest;

import com.example.demo.entity.Operators;
import com.example.demo.entity.ApplicationRequest;
import com.example.demo.service.OperatorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/operators")
public class OperatorsRestController {

    private final OperatorService operatorService;

    public OperatorsRestController(OperatorService operatorService) {
        this.operatorService = operatorService;
    }

    @GetMapping
    public List<Operators> getAllOperators() {
        return operatorService.getAllOperators();
    }

    @PostMapping
    public Operators addOperator(@RequestBody Operators operator) {
        return operatorService.addOperator(operator);
    }

    @PutMapping("/{id}/assign/{requestId}")
    public ApplicationRequest assignOperator(@PathVariable Long id, @PathVariable Long requestId) {
        return operatorService.assignToRequest(id, requestId);
    }
}
