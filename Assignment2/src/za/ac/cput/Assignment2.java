package za.ac.cput;

import java.util.Scanner;

public class Assignment2 {

    public static void main(String[] args) {

        Scanner kbd = new Scanner(System.in);

        // initialize a 2D array with integer values
        int[][] numbers = new int[4][4];

        // user input array 1
        System.out.print("Enter value 1 for array 1: ");
        numbers[0][0] = kbd.nextInt();

        System.out.print("Enter value 2 for array 1: ");
        numbers[0][1] = kbd.nextInt();

        System.out.print("Enter value 3 for array 1: ");
        numbers[0][2] = kbd.nextInt();

        System.out.print("Enter value 4 for array 1: ");
        numbers[0][3] = kbd.nextInt();

        // user input array 2
        System.out.print("Enter value 1 for array 2: ");
        numbers[1][0] = kbd.nextInt();

        System.out.print("Enter value 2 for array 2: ");
        numbers[1][1] = kbd.nextInt();

        System.out.print("Enter value 3 for array 2: ");
        numbers[1][2] = kbd.nextInt();

        System.out.print("Enter value 4 for array 2: ");
        numbers[1][3] = kbd.nextInt();

        // user input array 3
        System.out.print("Enter value 1 for array 3: ");
        numbers[2][0] = kbd.nextInt();

        System.out.print("Enter value 2 for array 3: ");
        numbers[2][1] = kbd.nextInt();

        System.out.print("Enter value 3 for array 3: ");
        numbers[2][2] = kbd.nextInt();

        System.out.print("Enter value 4 for array 3: ");
        numbers[2][3] = kbd.nextInt();

        // user input array 4
        System.out.print("Enter value 1 for array 4: ");
        numbers[3][0] = kbd.nextInt();

        System.out.print("Enter value 2 for array 4: ");
        numbers[3][1] = kbd.nextInt();

        System.out.print("Enter value 3 for array 4: ");
        numbers[3][2] = kbd.nextInt();

        System.out.print("Enter value 4 for array 4: ");
        numbers[3][3] = kbd.nextInt();

        // displaying the contents of the fully intialized array.
        System.out.println("\nFull array contents: ");

        // outer loop iterates through rows
        for (int i = 0; i < numbers.length; i++) {
            // inner loop iterates through columns
            for (int c = 0; c < numbers[i].length; c++) {
                System.out.print(numbers[i][c] + "\t");
            }
            System.out.println(""); // move to the next line after each row
        }

        // calculate and display the sum of individual rows
        int sum = 0;

        System.out.println("\nSum of numbers individual rows:");

        // outer loop iterates through rows
        for (int i = 0; i < numbers.length; i++) {
            // inner loop iterates through columns
            for (int c = 0; c < numbers[i].length; c++) {
                sum += numbers[i][c];
            }
            System.out.println("sum: " + sum);
            // you have to restart the sum otherwise it just adds onto the previous sum
            sum = 0;
        }

        // sum of principal diagonal
        int sumPd = 0;

        for(int i = 0; i < numbers.length; i++){
            sumPd += numbers[i][i];
        }
        System.out.println("\nsum of principal diagonal: " + sumPd);
        

    }// end of main

}// end of class
