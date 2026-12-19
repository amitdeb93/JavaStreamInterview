package com.interviewprerp.stream.easy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortLists {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 5, 1, 8, 3, 1, 2, 10);
        List<Integer> sortedAsc = numbers.stream()
                .distinct()
                .sorted() //By default its ascending order
                .collect(Collectors.toList());
        System.out.println(sortedAsc);

        List<Integer> soetedDesc = numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(soetedDesc);
    }
}
