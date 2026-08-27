package Practice;

public class Studentdemo extends Student{
    Studentdemo(){
        super(35 , " Veer" , "A");
    }

    static void main() {
        Studentdemo s1 = new Studentdemo();
        s1.printDetails();
    }

}
