import java.util.Scanner;

public class TypeCasting {
    static void main() {
        Scanner input = new Scanner(System.in);
//        float num = input.nextFloat();
//        System.out.println(num);

        int num = (int)(67.56f);
        System.out.println(num);

        // automatic type promotion in expressions
        int a = 257;
        byte b = (byte) (a); // max range for a byte is 256 , 257 %256 = 1
        System.out.println(b);
    }
}
