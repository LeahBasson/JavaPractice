package sumofarray;

public class SumOfArray {

    public static void main(String[] args) {
        // prints the sum of the even and odd integers in an array of 10 random numbers.

        int[] numbers = {3, 8, 5, 6, 2, 7, 1, 4, 10, 9};
        int sumOfEven = 0;
        int sumOfOdd = 0;

        // calculating sum
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                sumOfEven += numbers[i];
            }
            
            if (numbers[i] % 2 != 0) {
                sumOfOdd += numbers[i];
            } 
        }

        System.out.println("The sum of even numbers: " + sumOfEven);
        System.out.println("The sum of odd numbers: " + sumOfOdd);

    }// end of main

}// end of class
