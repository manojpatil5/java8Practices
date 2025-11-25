package com.example.java8Practices.day2;

import java.util.Arrays;
import java.util.List;

public class MaxAndMin {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 8, 1, 10, 3);

        Integer max = numbers.stream().max(Integer::compareTo).get();
        System.out.println("MAX: "+max);

        Integer min = numbers.stream().min(Integer::compareTo).get();
        System.out.println("MIN "+min);
    }
}
