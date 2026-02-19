package assignment2loop;

import java.util.Scanner;

public class Assignment2Loop {

    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);

        // initialize dimensions for numbers array;
        int rows = 4;
        int cols = 4;
        int[][] numbers = new int[rows][cols];

        // using for loop to input user input into arrays
        // outer loop for rows
        for (int i = 0; i < rows; i++) {
            // inner loop for columns
            for (int j = 0; j < cols; j++) {
                System.out.print(
                        "Enter value for row " + i + " , column " + j + " : ");
                numbers[i][j] = scn.nextInt(); // assign user input to element.
            }
        }

        // print values
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(numbers[i][j] + "\t");
            }
            System.out.println("");// move to the next line after each row
        }

    }// end of main

}// end of class
