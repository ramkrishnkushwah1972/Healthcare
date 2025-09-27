package com.healthcare.symptomtracker.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "symptom_logs")
public class SymptomLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;
    private String symptom;
    private LocalDateTime timestamp;

    public SymptomLog() {}

    public SymptomLog(String userId, String symptom) {
        this.userId = userId;
        this.symptom = symptom;
        this.timestamp = LocalDateTime.now();
    }

	public void setTimestamp(LocalDateTime now) {
		// TODO Auto-generated method stub
		
	}

    // Getters and setters
}