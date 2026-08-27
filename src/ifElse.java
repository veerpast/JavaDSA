import java.util.Scanner;

public class ifElse {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("What is your age ?");
        double age = sc.nextDouble();
        if (age > 18) {
            System.out.println("Can vote");
        } else if (age > 17) {
                System.out.println("You can apply for the voter card");

        } else if (age > 10) {
            System.out.println("You are a teenager");


        } else{
            System.out.println("You are not eligible to vote kido");
        }
        sc.close();
    }
}
