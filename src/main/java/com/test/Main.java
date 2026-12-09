package com.test;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Student Information ===");

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("Enter your score: ");
        double score = scanner.nextDouble();

        System.out.println("\n--- Result ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Score: " + score);

        if (score >= 80) {
            System.out.println("Grade: A");
        } else if (score >= 60) {
            System.out.println("Grade: B");
        } else if (score >= 40) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail");
        }

        System.out.println("\nNumbers from 1 to 5:");

        for (int i = 1; i <= 5; i++) {
            System.out.println("Number = " + i);
        }

        scanner.close();
    }
}