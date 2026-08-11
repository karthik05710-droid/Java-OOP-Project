// Employee class extends Person - demonstrates INHERITANCE
public class Employee extends Person {

    private String department;
    private double salary;

    public Employee(String name, int age, String department, double salary) throws InvalidAgeException {
        super(name, age);
        this.department = department;
        this.salary = salary;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Employee");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department + ", Salary: " + salary);
    }
}
