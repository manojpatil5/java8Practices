package com.example.java8Practices.day2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Startswith {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Arun", "Amit", "Ravi", "Anita", "Mahesh");

        List<String> print = names.stream().filter(name -> name.startsWith("A")).collect(Collectors.toList());
        System.out.println("Print names start with A "+print);
    }
}
