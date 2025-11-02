package com.example.checking_metrics.metrics_analyze.service;

import com.example.checking_metrics.metrics_analyze.dto.PersonDto;
import com.example.checking_metrics.metrics_analyze.repository.PersonRepository;
import com.example.checking_metrics.metrics_analyze.util.PersonDtoConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    @Autowired
    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public List<PersonDto> getAllPersons() {
       return personRepository.findAll().stream().map(PersonDtoConverter::convertPersonDto).collect(Collectors.toList());
    }
}
