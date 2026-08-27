package KunalDsaCourse;

import java.util.Scanner;

public class fibonacci {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int a = 0;
        int b = 1;
        int count = 2 ;
        while (count<=n){
            int temp = b;
            b = b + a;
            a = temp;
            count++;
        }
        System.out.println(b);
    }
}

// Leetcode 509 Fibonnaci Number Solution
//class Solution {
//    public int fib(int n) {
//        int previous = 0;
//        int current = 1;
//        while(n-- >0){
//            int next = previous + current;
//            previous = current;
//            current = next;
//        }
//        return previous;
//
//    }
//}