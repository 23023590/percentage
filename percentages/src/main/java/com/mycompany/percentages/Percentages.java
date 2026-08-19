/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages;

/**
 *
 * @author 23023590
 */
public class Percentages {

   

    public static void main(String[] args) {
        // Initialize two double variables
        double num1 = 2.0;
        double num2 = 5.0;

        // First call: num1 as a percentage of num2
        computePercent(num1, num2);

        // Second call: num2 as a percentage of num1 (reverse order)
        computePercent(num2, num1);
    }

    // Method to calculate and display the percentage
    public static void computePercent(double first, double second) {
        // Calculate the percentage
        double percentage = (first / second) * 100;

        // Display the formatted result
        System.out.println(first + " is " + percentage + " percent of " + second);
    }
}
    
