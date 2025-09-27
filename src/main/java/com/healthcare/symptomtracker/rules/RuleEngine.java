package com.healthcare.symptomtracker.rules;

import java.util.ArrayList;
import java.util.List;

public class RuleEngine {
    public List<String> generateSuggestions(String symptom) {
        List<String> suggestions = new ArrayList<>();
        switch (symptom.toLowerCase()) {
            case "fever":
                suggestions.add("Take your temperature regularly.");
                suggestions.add("Drink plenty of fluids.");
                suggestions.add("See a doctor if temperature exceeds 102°F.");
                break;
            case "cough":
                suggestions.add("Drink warm fluids.");
                suggestions.add("Rest and avoid irritants.");
                suggestions.add("Consult a doctor if cough persists more than 2 weeks.");
                break;
            default:
                suggestions.add("Monitor your symptom and seek medical advice if it worsens.");
        }
        return suggestions;
    }
}