package KunalDsaCourse;

import java.util.Scanner;

public class LargestNumber {
    static void main() {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        // Q. Find the largest of the three numbers.
//        int max = a;
//        if (b > max){
//            max = b;
//
//        }
//        if (c > max){
//            max = c;
//        }
        int max = Math.max(c, Math.max(a,b));
        System.out.println("The largest number is: " +  max);

    }
}
