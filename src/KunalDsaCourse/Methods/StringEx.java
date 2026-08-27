package KunalDsaCourse.Methods;

public class StringEx {
    static void main() {
        String personalised = mygreet("veer");
        System.out.println(personalised);
    }
    static String mygreet(String name){
        String greeting = "Hellllo " + name;
        return greeting;

    }
}
