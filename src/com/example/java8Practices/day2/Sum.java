package com.example.java8Practices.day2;

import java.util.Arrays;
import java.util.List;

public class Sum {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(2, 4, 6, 8);

        Integer sum = numbers.stream().reduce(0, (a, b) -> a + b);

        System.out.println("sum using reduce "+sum);
    }
}
