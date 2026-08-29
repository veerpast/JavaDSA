package ScalerDSAtutorial;

import java.util.Arrays;
import java.util.Collections;

public class arrayspractice {
    public static void f2(){
        String[] fruits = {"orange", "grape", "kiwi"};
        //Arrays.sort(fruits);
        Arrays.sort(fruits, Collections.reverseOrder());

        System.out.println(Arrays.toString(fruits));
    }
    public static void f1() {
        int[] numbers = { 4 , 4, 12, 6 , 2 ,6 };
        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers));
    }

    static void main() {
        f2();
    }
}
