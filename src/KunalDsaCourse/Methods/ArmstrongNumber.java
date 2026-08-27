package KunalDsaCourse.Methods;

public class ArmstrongNumber {

    public static void main(String[] args) {

        System.out.println("3-Digit Armstrong Numbers:");

        for (int i = 100; i < 1000; i++) {
            if (isArmstrong(i)) {
                System.out.print(i + " ");
            }
        }
    }

    // Method to check Armstrong number
    static boolean isArmstrong(int n) {

        int original = n;
        int sum = 0;

        while (n > 0) {
            int rem = n % 10;
            sum = sum + rem * rem * rem;
            n = n / 10;
        }

        return sum == original;
    }
}