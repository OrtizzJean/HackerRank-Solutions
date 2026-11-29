/*
 * Plataforma: HackerRank
 * Desafio: Java Loops II
 * https://www.hackerrank.com/challenges/java-loops/problem?isFullScreen=true
 * Autor: Jean Ortiz (OrtizzJean)
 * Data: 29/11/2026
 * Descrição: We use the integers , , and  to create the following series:
   (a + 2^0 * b), (a + 2^0 * b + 2^1 * b), ..., (a + 2^0 * b + 2^1 * b + ... + 2^n-1 * b)
   You are given  queries in the form of , , and . For each query, print the series corresponding to the given
   , , and  values as a single line of  space-separated integers.
 */

import java.io.IOException;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
       // Read number of queries
        int q = sc.nextInt();
        StringBuilder output = new StringBuilder();
        
        for(int i = 0; i< q; i++){
            int a = sc.nextInt();
            int b = sc.nextInt();
            int n = sc.nextInt();
            
            // Use long to avoid overflow if n is larger in extended test cases
            long current = a;
            long powerOfTwo = 1;
            
            for(int j = 0; j < n; j++){
                current += powerOfTwo * b;
                output.append(current);
                if(j < n - 1){
                    output.append(' ');
                }
                powerOfTwo <<= 1;
            }
            output.append('\n');
        }
        System.out.print(output.toString());
        sc.close();
    }
}
