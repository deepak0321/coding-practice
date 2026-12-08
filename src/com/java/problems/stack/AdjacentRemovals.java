package com.java.problems.stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class AdjacentRemovals {
    public static void main(String[] args) {
        System.out.println(resultingString("zadb"));
    }
    public static String resultingString(String s) {
        Deque<Character> deque = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(!deque.isEmpty()){
                int diff = deque.peek() - c;
                if(diff == -1 || diff == 1 || diff == -25 || diff == 25){
                    deque.pop();
                }else{
                    deque.push(c);
                }
            }else{
                deque.push(c);
            }
        }
        for(char c: deque){
            sb.append(c);
        }
        return sb.reverse().toString();
    }
}
