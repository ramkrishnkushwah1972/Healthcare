package com.healthcare.symptomtracker.repository;

import com.healthcare.symptomtracker.model.SymptomLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SymptomLogRepository extends JpaRepository<SymptomLog, Long> {}