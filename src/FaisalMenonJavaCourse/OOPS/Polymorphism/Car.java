package FaisalMenonJavaCourse.OOPS.Polymorphism;

public class Car extends Vehicle {
    private int doors;

    public Car(String brand , int speed , int doors){
        super(brand, speed);
        this.doors = doors; // super is used to call the parent class constructor and then the values are passed in main function objects
    }
    @Override
    public void displayInfo(){
        System.out.println("Brand: " + brand + ", Speed: " + speed + " Km/hr" + " number of doors: " + doors);
    }
}









// Override of method is used to print private variables of a child class.


// this keyword is used to access private attributes or variables of a class , also used during encapsulation.