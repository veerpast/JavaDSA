package FaisalMenonJavaCourse.constructors;


public class ConstructorDemo {
    static void main() {
        Car car1 = new Car(300 , "toyota" , "blck"); // new object named car1 of class Car. also objects are an instance of a class , like here car1 is an instance of Car class.
//        car1.speed = 100;
//        car1.brand = "toyota";
//        car1.color = "Red";
        car1.drive();
        car1.getSpeed();
        System.out.println(car1.getSpeed());

        Car car3 = new Car(200, "honda" , "black");
        car3.drive();
//        Car car2 = new Car();
//        car2.brand = "kia";
//        car2.color = "white";
//        car2.drive();


    }
}