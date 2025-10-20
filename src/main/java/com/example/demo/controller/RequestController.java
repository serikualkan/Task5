package com.example.demo.controller;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.entity.Operators;
import com.example.demo.repository.ApplicationRequestRepository;
import com.example.demo.repository.CoursesRepository;
import com.example.demo.repository.OperatorsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class RequestController {

    private final ApplicationRequestRepository requestRepo;
    private final CoursesRepository coursesRepo;
    private final OperatorsRepository operatorsRepo;

    // 🏠 Главная страница перенаправляет на список заявок
    @GetMapping("/")
    public String home() {
        return "redirect:/requests";
    }

    // 📋 Отображение всех заявок + фильтрация (все / новые / обработанные)
    @GetMapping("/requests")
    public String listRequests(@RequestParam(required = false) String filter, Model model) {
        List<ApplicationRequest> requests;

        if ("new".equals(filter)) {
            requests = requestRepo.findByHandledFalse();
            model.addAttribute("title", "🟡 Новые заявки");
        } else if ("handled".equals(filter)) {
            requests = requestRepo.findByHandledTrue();
            model.addAttribute("title", "🟢 Обработанные заявки");
        } else {
            requests = requestRepo.findAll();
            model.addAttribute("title", "📋 Все заявки");
        }

        model.addAttribute("requests", requests);
        return "requests";
    }

    // 📝 Страница добавления новой заявки
    @GetMapping("/add-request")
    public String addRequestPage(Model model) {
        model.addAttribute("courses", coursesRepo.findAll());
        return "add-request";
    }

    // 💾 Сохранение новой заявки
    @PostMapping("/add-request")
    public String addRequest(ApplicationRequest request) {
        request.setHandled(false);
        requestRepo.save(request);
        return "redirect:/requests";
    }

    // 👩‍💼 Назначение операторов на заявку
    @GetMapping("/assign/{id}")
    public String assignPage(@PathVariable Long id, Model model) {
        ApplicationRequest request = requestRepo.findById(id).orElse(null);

        // Если заявка не найдена, показываем страницу с ошибкой
        if (request == null) {
            model.addAttribute("error", "Заявка с ID " + id + " не найдена.");
            return "error";  // Страница с ошибкой
        }

        model.addAttribute("request", request);
        model.addAttribute("operators", operatorsRepo.findAll());
        return "assign";
    }

    // 📝 Назначение операторов (обработчик для формы)
    @PostMapping("/assign/{id}")
    public String assignOperators(@PathVariable Long id, @RequestParam List<Long> operatorIds) {
        ApplicationRequest request = requestRepo.findById(id).orElseThrow();
        List<Operators> selectedOps = operatorsRepo.findAllById(operatorIds);
        request.setOperators(selectedOps);
        request.setHandled(true);
        requestRepo.save(request);
        return "redirect:/requests";
    }
}
