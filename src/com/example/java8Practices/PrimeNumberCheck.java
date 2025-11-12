package com.example.java8Practices;

import java.util.stream.IntStream;

public class PrimeNumberCheck {

    public static void main(String[] args) {
        int number = 29;
        boolean isPrime = isPrime(number);
        System.out.println(number + (isPrime ? " is a prime number." : " is not a prime number."));

    }

    public static boolean isPrime(int number){
        if (number <= 1)
            return false;
        return IntStream.rangeClosed(2 , (int)Math.sqrt(number)).noneMatch(i -> number % i == 0);
    }
}
