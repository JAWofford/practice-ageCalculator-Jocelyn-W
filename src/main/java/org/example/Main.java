package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter their age
        System.out.print("Enter your current age: ");
        int age = scanner.nextInt();


        // Calculate the years to 100 of user
        int yearsToHundred = 100 - age;
        System.out.println("It is " + yearsToHundred + " years until you reach 100 years old.");

    }
}