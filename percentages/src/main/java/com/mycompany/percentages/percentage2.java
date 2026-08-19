/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.percentages;

/**
 *
 * @author 23023590
 */
import java.util.Scanner;

public class percentage2 {

    public static void main(String[] args) {
        // Create a Scanner object for keyboard input
        Scanner input = new Scanner(System.in);

        // Prompt user and read the first double
        System.out.print("Enter the first number: ");
        double num1 = input.nextDouble();

        // Prompt user and read the second double
        System.out.print("Enter the second number: ");
        double num2 = input.nextDouble();

        // First call
        computePercent(num1, num2);

        // Second call (reverse order)
        computePercent(num2, num1);
        
        // Close the scanner resource
        input.close();
    }

    // Method remains the same as Part A
    public static void computePercent(double first, double second) {
        double percentage = (first / second) * 100;
        System.out.println(first + " is " + percentage + " percent of " + second);
    }
}
    

