package com.interviewprerp.stream.supereasy;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFirstNumberGreaterThan {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 7, 12, 5, 11, 20);
        Optional<Integer> result = numbers.stream()
                .filter(n -> n > 10) // [12, 11, 20]
                .sorted() // [11, 12, 20]
                .findFirst();// 11

        System.out.println(result.get());
    }
}
