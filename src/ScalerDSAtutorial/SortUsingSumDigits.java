package ScalerDSAtutorial;

import java.util.ArrayList;
import java.util.Collections;

public class SortUsingSumDigits {
    public static int getSum(Integer x){
        int sum = 0;
        while (x > 0){
            sum = sum +  x%10;
            x = x/10;
        }
        return sum;
    }
    public static void main (String[] args){
        ArrayList<Integer> A = new ArrayList<>();
        A.add(10);
        A.add(14);
        A.add(22);
        A.add(34);
        A.add(44);
        A.add(59);


        //Using
        Collections.sort(A , (a , b) -> (getSum(a)-getSum(b)));
        System.out.println(A);
    }
}
