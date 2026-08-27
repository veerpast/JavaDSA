public class MaxOfThreeNumbers {
    static void main() {
        int a = 4;
        int b = 8;
        int c = 2;

        if(a > b){
            System.out.println("a is bigger than b");
            if(a > c){
                System.out.println("a is bigger than c");
                System.out.println("a is largest" + a);
            } else {
                System.out.println("c is largest" + c);

            }
        } else{
            System.out.println("b is bigger than a ");
            if(b > c){
                System.out.println("b is largest" + b);
            }
        }

    }

}
