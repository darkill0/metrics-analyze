package com.example.checking_metrics.metrics_analyze.util;

import com.example.checking_metrics.metrics_analyze.dto.PersonDto;
import com.example.checking_metrics.metrics_analyze.entity.Person;
import org.springframework.stereotype.Component;


public class PersonDtoConverter {

    public static PersonDto convertPersonDto(Person person) {
        return PersonDto.builder().id(person.getId()).name(person.getName()).email(person.getEmail()).orders(person.getOrders()).build();
    }


}
