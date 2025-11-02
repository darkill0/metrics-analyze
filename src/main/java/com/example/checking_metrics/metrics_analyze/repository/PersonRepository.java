package com.example.checking_metrics.metrics_analyze.repository;

import com.example.checking_metrics.metrics_analyze.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
}
