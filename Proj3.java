/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.proj3;

/**
 *
 * @author PC
 */
public class Proj3 {

    public static void main(String[] args) {

        int[] numbers = {15, 40, 25, 80, 10};

        int largest = numbers[0];

        for (int number : numbers) {

            if (number > largest) {
                largest = number;
            }
        }

        System.out.println("Largest = " + largest);
    }
}
