package week10;

import java.util.Arrays;

public class Numberarrary29 {
    public static void main(String[] args) {
    
        int[] numbers = new int[4];
        System.out.println(Arrays.toString(numbers));
    

        numbers [0] = 5;
        numbers [1] = 13;
        numbers [2] = -7;
        numbers [3] = 17;

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers["+ i + "] = " + numbers[i]); 
        }

       for (int number : numbers) {
        System.out.println(number);
    }
       
    }
    
    
}
