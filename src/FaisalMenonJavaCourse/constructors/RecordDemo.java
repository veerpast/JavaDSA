package FaisalMenonJavaCourse.constructors;
record Bike(String brand , int speed){}
public class RecordDemo {
    static void main() {
        Bike bike = new Bike("BMW", 220);
        System.out.println("Bramd: " + bike.brand());
        System.out.println("speed: " + bike.speed());
    }
}
