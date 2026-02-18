
package za.ac.cput;


public class Example {

    
    public static void main(String[] args) {
        // 2D Array Example
        
        // when you know the values
        int[][] matrix = {
            {10,20,30,40},
            {50,60,70,80},
            {90,100,110,120},
            {130,140,150,160}
        };
        
        // traverse the array to display each element.
        for (int i = 0; i < matrix.length; i++){
            System.out.print(matrix[i][i] + "");
        }
        
        
    }// end of main
    
}// end of class
