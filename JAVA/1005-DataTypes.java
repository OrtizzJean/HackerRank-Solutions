/*
 * Plataforma: HackerRank
 * Desafio: Java Datatypes
 * Link: https://www.hackerrank.com/challenges/java-datatypes/problem
 * Autor: Jean Ortiz (OrtizzJean)
 * Data: 07/12/2026
 * Conceitos: Tipos primitivos inteiros, Classes Wrapper (MIN_VALUE/MAX_VALUE), Tratamento de exceções (try-catch)
 */

import java.util.*;
import java.io.*;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            try {
                long x = sc.nextLong();
                System.out.println(x + " can be fitted in:");

                if (x >= Byte.MIN_VALUE && x <= Byte.MAX_VALUE) {
                    System.out.println("* byte");
                }
                if (x >= Short.MIN_VALUE && x <= Short.MAX_VALUE) {
                    System.out.println("* short");
                }
                if (x >= Integer.MIN_VALUE && x <= Integer.MAX_VALUE) {
                    System.out.println("* int");
                }
                if (x >= Long.MIN_VALUE && x <= Long.MAX_VALUE) {
                    System.out.println("* long");
                }
            } catch (Exception e) {
                System.out.println(sc.next() + " can't be fitted anywhere.");
            }
        }

        sc.close();
    }
}
