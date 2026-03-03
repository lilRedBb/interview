package com.bfteam2.interviews.nonweb;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class praticeLambda {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,4,5,5,66,7);
//
//        List<Integer> res = nums.stream().filter(x->x%2==0).collect(Collectors.toList());
//
//        List<String> names = Arrays.asList("jobh","jiby","zoye");
//        List<String> afterNames = names.stream()
//                .map(x->x.substring(0,1).toUpperCase()+x.substring(1))
//                .collect(Collectors.toList());
//
//        List<String> allUppers = names.stream().map(String::toUpperCase).collect(Collectors.toList());
//
//        Optional<Integer> biggest = nums.stream().max(Integer::compareTo);
//
//        Optional<Integer> biggest2 =
//                nums.stream().max(Integer::compare);
//
//        Optional<Integer> biggest3 =
//                nums.stream().max((a, b) -> a-b);


        List<String> words = Arrays.asList("java","api","stream","lambda");
        Map<Integer, List<String>> lengthMap = words.stream().collect(Collectors.groupingBy(String::length));

        lengthMap.entrySet().stream()
                .forEach(e-> System.out.println(e.getKey()+" : "+e.getValue()));

        Map<Boolean, List<Integer>> oddEvens = nums.stream().collect(Collectors.partitioningBy(n->n%2==0));

        oddEvens.entrySet().stream().forEach(e-> System.out.println(e.getKey()+" : " +e.getValue()));


        List<List<String>> data = Arrays.asList(
                Arrays.asList("a","b"),
                Arrays.asList("c","d")
        );

        List<String> flatRes = data.stream().flatMap(List::stream).collect(Collectors.toList());
        List<String> flatRes2 = data.stream().flatMap(l->l.stream()).collect(Collectors.toList());


    }
}
