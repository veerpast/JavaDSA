package Practice;

public class Student {
    int roll ;
    String name;
    String section ;

    Student(int roll , String name, String section){
        this.roll = roll;
        this.name = name;
        this.section = section;
    }
    public void printDetails() {
        System.out.println("Student Details:");
        System.out.println(this.name+ ", "+", " + this.roll + ", " + section);
    }

}
