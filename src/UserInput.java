
import java.util.Scanner;
public class UserInput {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("what is your age veer ?");
        int age = sc.nextInt();
        sc.close();
        System.out.println("Your age is " + age);

    }
}
