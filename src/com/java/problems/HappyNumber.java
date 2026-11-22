package com.java.problems;

import java.util.HashSet;
import java.util.Set;

public class HappyNumber {
    public static void main(String[] args) {
        int n = 19;
        System.out.println(isHappy(2));
    }

    public static boolean isHappy(int n) {
        boolean isHappy = false;
        int i = 0;
        int value = 0;
        String num = String.valueOf(n);
        Set<Integer> seen = new HashSet<>();
        do {
            value = 0;
            while (i < num.length()) {
                int digit = num.charAt(i) - '0';
                value += digit * digit;
                i++;
            }
            if (i + 1 > num.length()) i = 0;
            num = String.valueOf(value);
            if(!seen.add(value)) return false;
        } while (value != 1);
        return true;
    }
}
