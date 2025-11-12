package com.example.java8Practices;

import java.time.LocalDate;
import java.time.Period;

public class CalculateAge {

    public static void main(String[] args) {
        LocalDate birthday =  LocalDate.of(1991,01,05);
        LocalDate today = LocalDate.now();
        int years = Period.between(birthday, today).getYears();
        System.out.println("Years : "+years);
    }
}
