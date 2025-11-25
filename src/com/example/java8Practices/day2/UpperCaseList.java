package com.example.java8Practices.day2;

import java.util.Arrays;
import java.util.List;

public class UpperCaseList {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Manoj", "Prachiti", "Veeru", "Jay");
        list.stream().map(str -> str.toUpperCase()).forEach(System.out::println);

    }
}
