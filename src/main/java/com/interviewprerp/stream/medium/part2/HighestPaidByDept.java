package com.interviewprerp.stream.medium.part2;

import com.interviewprerp.stream.medium.part1.dto.Employee;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HighestPaidByDept {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "John", "HR", 50000),
                new Employee(2, "Jane", "IT", 70000),
                new Employee(3, "Mike", "HR", 80000),
                new Employee(4, "Sara", "HR", 60000),
                new Employee(5, "Paul", "HR", 55000)
        );

        Map<String, List<Employee>> collect = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.toList()
                ));

        System.out.println(collect);
    }
}
