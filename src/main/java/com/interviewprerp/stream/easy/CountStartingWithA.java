package com.interviewprerp.stream.easy;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CountStartingWithA {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple", "Banana", "Avocado", "Mango", "Apricot");
        List<String> fruitNameStartingWithA = fruits.stream()
                .filter(n -> n.startsWith("A"))
                .collect(Collectors.toList());

        System.out.println(fruitNameStartingWithA);

        long noOfFruitsWithA = fruits.stream()
                .filter(n -> n.startsWith("A"))
                .count();

        System.out.println(noOfFruitsWithA);
    }
}
