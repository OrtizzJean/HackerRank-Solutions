/*
 * Plataforma: HackerRank
 * Desafio: Java Loops I
 * https://www.hackerrank.com/challenges/java-loops-i/problem?isFullScreen=true
 * Autor: Jean Ortiz (OrtizzJean)
 * Data: 29/11/2026
 *
 * In this challenge, we're going to use loops to help us do some simple math.

Task
Given an integer, , print its first  multiples. Each multiple  (where ) should be printed on a new line in the form: N x i = result.
 */

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;



public class Solution {
    public static void main(String[] args) throws IOException {
                
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for (int i = 1; i <= 10; i++){
            int result = n * i;
            System.out.println(n + " x " + i + " = " + result);
        }

        sc.close();
    }
}
