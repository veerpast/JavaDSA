package FaisalMenonJavaCourse.OOPS.Polymorphism;

public class Bike extends Vehicle {
    private boolean hasCarrier;

    public Bike(String brand , int speed , boolean hasCarrier){
        super(brand, speed);
        this.hasCarrier = hasCarrier;


    }
    @Override
    public void start(){
        System.out.println("Starting bike...");
    }
    public void start(String greet){
        System.out.println("Starting bike..." + greet);
    }
    @Override
    public void displayInfo() {
        System.out.println(
                "Brand: " + brand +
                        ", Speed: " + speed +
                        " Km/hr, Has Carrier: " + hasCarrier
        );
    }
}
