package com.example.java8Practices;

import java.security.Key;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDuplicatesElement {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Java", "Python", "Java", "C");

//        Set<String> result = names.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
//                .entrySet().stream().filter(entry -> entry.getValue() > 1)
//                .map(Map.Entry::getKey).collect(Collectors.toSet());
//
//        System.out.println(result);
        HashSet<String> set = new HashSet<>();
        Set<String> collect = names.stream().filter(n -> !set.add(n)).collect(Collectors.toSet());
        System.out.println(collect);
    }
}
