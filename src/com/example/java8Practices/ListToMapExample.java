package com.example.java8Practices;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
//This program converts a list of strings into a map where the key is the string, and the value is its length.
public class ListToMapExample {
    public static void main(String[] args) {
        List<String> items = List.of("apple", "banana", "cherry");
        Map<String, Integer> itemMap = items.stream()
                .collect(Collectors.toMap(item -> item, String::length));
        itemMap.forEach((key, value) -> System.out.println(key + ": " + value));
    }
}