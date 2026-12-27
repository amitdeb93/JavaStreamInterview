package com.interviewprerp.stream.medium.part2;

import com.interviewprerp.stream.medium.part1.dto.Employee;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DepartmentEmployeeCount {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "John", "IT", 50000),
                new Employee(2, "Alice", "HR", 70000),
                new Employee(3, "Mike", "IT", 80000),
                new Employee(4, "Sara", "HR", 60000),
                new Employee(5, "David", "Finance", 55000),
                new Employee(6, "Eve", "IT", 55000),
                new Employee(7, "Frank", "Finance", 55000),
                new Employee(8, "Ala", "Operations", 55000)

        );

        Map<String, Long> map = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

        System.out.println(map);

        List<Map.Entry<String, Long>> list = map.entrySet().stream()
                .filter(e -> e.getValue() > 2)
                .collect(Collectors.toList());

        System.out.println(list);

        List<String> collect = map.entrySet().stream()
                .filter(e -> e.getValue() > 2)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        System.out.println(collect);
    }
}
