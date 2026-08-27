package FaisalMenonJavaCourse.OOPS.Encapsulation;
class Car {

    private int speed;
    private String brand;
    private String color;

    public Car(int speed, String brand, String color) {
        System.out.println("Constructor is called");
        this.speed = speed;
        setSpeed(speed);
        this.brand = brand;
        this.color = color;
    }

    public void drive() {
        System.out.println(brand + " is driving at " + speed);

    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        if (speed < 0)
            speed=0;
        this.speed = speed;
    }
}

public class EncapsulationDemo { // practice by which you keep the internal object state hidden
    static void main() {
       Car car1 = new Car(300 , "toyota" , "blck");
        car1.drive();
        Car car2 = new Car(200, "honda" , "black");
        car2.drive();

    }
}
