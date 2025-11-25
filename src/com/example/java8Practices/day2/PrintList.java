package com.example.java8Practices.day2;

import java.util.Arrays;
import java.util.List;

public class PrintList {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("Manoj", "Prachiti", "Veeru", "Jay");
        list.stream().forEach(System.out::println);
       // list.forEach(names -> System.out.println(names));

    }
}
