package KunalDsaCourse;

import java.util.Scanner;

public class switchCase {
    static void main() {
        Scanner in = new Scanner(System.in);
        String fruit = in.next();
        switch (fruit){
            case "Mango":
                System.out.println("King of fruits");
                break;
            case "Apple":
                System.out.println("Good for health");
                break;
            case "Orange":
                System.out.println("Very tasty");

        default:
                System.out.println("Valid fruit required");
        }
    }
}
