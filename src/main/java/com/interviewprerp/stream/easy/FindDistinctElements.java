package com.interviewprerp.stream.easy;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDistinctElements {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 2, 8, 2, 3, 5, 9, 3);
        //5,2,8,3,9
        //set doesnt maintain order
        Set<Integer> unique = numbers.stream()
                .collect(Collectors.toSet());

        System.out.println(unique);
        //if order is required
        List<Integer> collect = numbers.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println(collect);
    }
}
