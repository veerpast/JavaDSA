import java.util.Scanner;

public class SwitchLearn {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the day");
        int day = sc.nextInt();
        switch (day){
            case 1:
                System.out.println("Today is Monday");break;

            case 2:
                System.out.println("Today is Tuesday"); break;
            case 3:
                System.out.println("Today is Wednesday"); break;
            default:
                System.out.println("Sunday");

        }
    }
}
