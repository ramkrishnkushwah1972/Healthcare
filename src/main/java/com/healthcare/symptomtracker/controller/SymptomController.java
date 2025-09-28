package com.healthcare.symptomtracker.controller;

import com.healthcare.symptomtracker.model.SymptomLog;

import com.healthcare.symptomtracker.service.SymptomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SymptomController {

    @Autowired
    private SymptomService symptomService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/log")
    public String showLogForm(Model model) {
        model.addAttribute("symptomLog", new SymptomLog());
        return "log";
    }

    @PostMapping("/log")
    public String logSymptom(@ModelAttribute SymptomLog symptomLog, Model model) {
        symptomService.logSymptom(symptomLog);
        model.addAttribute("message", "Symptom logged successfully!");
        return "log";
    }

    @GetMapping("/suggestions")
    public String getSuggestions(@RequestParam String symptom, Model model) {
        model.addAttribute("symptom", symptom);
        model.addAttribute("suggestions", symptomService.getSuggestions(symptom));
        return "suggestions";
    }

    @GetMapping("/logs")
    public String viewLogs(Model model) {
        model.addAttribute("logs", symptomService.getAllLogs());
        return "logs";
    }
}
