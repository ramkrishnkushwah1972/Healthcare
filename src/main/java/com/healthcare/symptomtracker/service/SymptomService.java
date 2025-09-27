package com.healthcare.symptomtracker.service;

import com.healthcare.symptomtracker.model.SymptomLog;
import com.healthcare.symptomtracker.repository.SymptomLogRepository;
import com.healthcare.symptomtracker.rules.RuleEngine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SymptomService {

    @Autowired
    private SymptomLogRepository repository;

    private RuleEngine ruleEngine = new RuleEngine();

    public SymptomLog logSymptom(SymptomLog log) {
        log.setTimestamp(java.time.LocalDateTime.now());
        return repository.save(log);
    }

    public List<String> getSuggestions(String symptom) {
        return ruleEngine.generateSuggestions(symptom);
    }

    public List<SymptomLog> getAllLogs() {
        return repository.findAll();
    }
}
