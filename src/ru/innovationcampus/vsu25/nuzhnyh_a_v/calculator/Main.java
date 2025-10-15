package ru.innovationcampus.vsu25.nuzhnyh_a_v.calculator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        int c = a + b;
        System.out.println(c);
    }
}