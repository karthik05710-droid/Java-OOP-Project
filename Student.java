// Student class extends Person - demonstrates INHERITANCE
public class Student extends Person {

    private String course;
    private double marks;

    public Student(String name, int age, String course, double marks) throws InvalidAgeException {
        super(name, age); // calling parent constructor
        this.course = course;
        this.marks = marks;
    }

    // Implementing the abstract method - demonstrates ABSTRACTION
    @Override
    public void displayRole() {
        System.out.println("Role: Student");
    }

    // Overriding parent method - demonstrates POLYMORPHISM (Method Overriding)
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Course: " + course + ", Marks: " + marks);
    }

    // Method Overloading - another form of POLYMORPHISM
    public void displayInfo(String greeting) {
        System.out.println(greeting + " " + getName());
    }
}
