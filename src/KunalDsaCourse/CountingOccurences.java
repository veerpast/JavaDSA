package KunalDsaCourse;

public class CountingOccurences {
    static void main(String []args){
        int n = 455536;
        int count = 0;
        while (n > 0){
            int rem = n % 10;
            if (rem == 4){
                count++;
            }
             n = n /10;
        }
        System.out.println(count);

    }
}
