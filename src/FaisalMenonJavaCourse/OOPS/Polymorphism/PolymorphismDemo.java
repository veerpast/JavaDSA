package FaisalMenonJavaCourse.OOPS.Polymorphism;

public class PolymorphismDemo {
   public static void main(String[] args) {
        Car c1 = new Car("toyota" , 234 , 4);
        c1.displayInfo();

        Bike b1 = new Bike("Honda" , 150 , true);
            b1.displayInfo();

            c1.start();
            b1.start();

            Vehicle v1 = new Vehicle("MG HECTOR" , 350);
            v1.start();

            // Method Overriding (Runtime Polymorphism)
            Vehicle v2 = new Bike("Triumph" , 200 , true);
            v2.start();
            v2.displayInfo();
            // Method overloading : same methods but different parameters are passed
            b1.start("Hello");



    }

}
