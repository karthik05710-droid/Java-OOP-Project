// Abstract class - demonstrates ABSTRACTION
public abstract class Person {

    // private fields - demonstrates ENCAPSULATION
    private String name;
    private int age;

    public Person(String name, int age) throws InvalidAgeException {
        if (age <= 0) {
            throw new InvalidAgeException("Age must be greater than 0. Given: " + age);
        }
        this.name = name;
        this.age = age;
    }

    // Getters and Setters - ENCAPSULATION
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Abstract method - must be implemented by child classes
    public abstract void displayRole();

    // Normal method that child classes can inherit or override - POLYMORPHISM
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}
