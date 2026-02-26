package com.bfteam2.interviews.nonweb;


import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;



public class PractiveLambda {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6);
        List<Integer> res =  nums.stream().filter(x->x%2==0).collect(Collectors.toList());

        int sum = nums.stream().reduce(0,Integer::sum);

        List<String> names = Arrays.asList("john", "mike", "anna");
        List<String> nameRes = names.stream().map(String::toUpperCase).collect(Collectors.toList());

        List<String> nameResOneLetterUpper = names.stream()
                .map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))
                .collect(Collectors.toList());


        Optional<Integer> max = nums.stream()
                .max(Integer::compareTo);



//        List<String> result = employees.stream()
//                .filter(e -> e.getSalary() > 5000)
//                .map(Employee::getName)
//                .collect(Collectors.toList());

//        List<Employee> result = employees.stream()
//                .sorted(Comparator.comparing(Employee::getSalary))
//                .collect(Collectors.toList());

//        Map<String, Integer> map =
//                employees.stream()
//                        .collect(Collectors.toMap(
//                                Employee::getName,
//                                Employee::getSalary
//                        ));

        List<List<String>> data = Arrays.asList(
                Arrays.asList("A","B"),
                Arrays.asList("C","D")
        );

        List<String> result = data.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

}
