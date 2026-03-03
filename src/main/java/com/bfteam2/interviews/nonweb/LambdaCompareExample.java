package com.bfteam2.interviews.nonweb;

import java.util.*;

public class LambdaCompareExample {
    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(5, 2, 9, 1, 7);

        // Lambda expression to sort in descending order
        nums.sort((a, b) -> b - a);

        System.out.println(nums);
    }
}
