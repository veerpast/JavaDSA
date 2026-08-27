package FaisalMenonJavaCourse.constructors;

public class Car {

    int speed;
    String brand;
    String color;

    public Car(int speed, String brand, String color) {
        System.out.println("Constructor is called");
        this.speed = speed;
        this.brand = brand;
        this.color = color;
    }

    public void drive() {
        System.out.println(brand + " is driving at " + speed);

    }

    public int getSpeed() {
        return speed;
    }
}