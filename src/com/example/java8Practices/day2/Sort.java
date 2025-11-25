package com.example.java8Practices.day2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Sort {

    public void printMe(){
        //Sort names as per length
        List<String> list = Arrays.asList("Ravi", "Amit", "Manoj", "Priya");
      //  List<String> sortedListByString = list.stream().map(String::length).sorted().collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> list = Arrays.asList("Ravi", "Amit", "Manoj", "Priya");

        List<String> sortedList = list.stream().sorted().collect(Collectors.toList());
        System.out.println(sortedList);

        //printMe();

    }

}
