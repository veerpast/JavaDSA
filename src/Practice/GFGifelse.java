// take a input n from user , print sum of first n natural numbers
//  if user enters negative number then show error and exit


package Practice;

import java.util.Scanner;

public class GFGifelse {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a number ");
        int n = sc.nextInt();
        if (n < 0){
            System.out.println("Invalid Input");
            return;

        }
        System.out.println(n*(n+1)/2);
    }
}
