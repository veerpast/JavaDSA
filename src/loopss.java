import java.util.Scanner;

public class loopss {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :");
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 1 ; i<=n ;i++){
            sum += 2*i;
        }
        System.out.println(sum);
    }
}
