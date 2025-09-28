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

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getSymptom() {
		return symptom;
	}

	public void setSymptom(String symptom) {
		this.symptom = symptom;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	@Override
	public String toString() {
		return "SymptomLog [id=" + id + ", userId=" + userId + ", symptom=" + symptom + ", timestamp=" + timestamp
				+ "]";
	}

    
}