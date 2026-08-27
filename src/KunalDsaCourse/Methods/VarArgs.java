package KunalDsaCourse.Methods;

import java.lang.reflect.Array;
import java.util.Arrays;

public class VarArgs {
    static void main() {
        fun(2 ,3, 2,2,2,1,32,4456);

    }
    static void fun(int ...v){
        System.out.println(Arrays.toString(v));
    }

}
