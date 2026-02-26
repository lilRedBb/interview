package com.bfteam2.interviews.nonweb;

import java.util.*;
import java.util.stream.Collectors;

public class PracticeLambda2 {

    class Employee {
        String name;
        int salary;

        public int getSalary() { return salary; }
    }
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,2,4,5,1,6);

        Set<Integer> seen = new HashSet<>();
        Set<Integer> nonDup = nums.stream().filter(n->!seen.add(n)).collect(Collectors.toSet());

        Set<Integer> unique = new HashSet<>(nums);

        List<String> words =
                Arrays.asList("java", "stream", "api", "lambda");

        Map<Integer, List<String>> result =
                words.stream()
                        .collect(Collectors.groupingBy(String::length));


        Map<Boolean, List<Integer>> resultOddEven =
                nums.stream()
                        .collect(Collectors.partitioningBy(n -> n % 2 == 0));

//        double avg = employees.stream()
//                .collect(Collectors.averagingInt(Employee::getSalary));

    }
}
