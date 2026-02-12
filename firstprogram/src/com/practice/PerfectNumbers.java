package com.practice;

import java.util.Scanner;


public class PerfectNumbers {

    static boolean isPerfect(int num) {
        int sum = 0;
        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }

        if (sum == num) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check if it is a perfect number or not:");
        int n = sc.nextInt();

        boolean perfect = isPerfect(n);

        if (perfect) {
            System.out.println(n + " is a Perfect Number");
        } else {
            System.out.println(n + " is NOT a Perfect Number");
        }

        sc.close();
    }
}
