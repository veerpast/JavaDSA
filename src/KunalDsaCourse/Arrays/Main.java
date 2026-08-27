package KunalDsaCourse.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    static void main() {

        Scanner in = new Scanner(System.in);
        int [] arr; // declaration of array, arr is getting defined in the stack
        arr = new int[5]; // initialisation : actually here object is being created in the stack.

        // Giving array inputs using for loops
        for (int i = 0; i< arr.length;i++){
            arr[i] = in.nextInt();

        }
        System.out.println(Arrays.toString(arr)); // direct way to print an array

        // using for each loop to traverse the array and print the elements
        for(int num : arr){ // for every element in the array , print the element
            System.out.println(num + " "); // here num represents element of the array
        }

        String[] str = new String[4];

    }
}
