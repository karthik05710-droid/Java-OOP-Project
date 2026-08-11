public class Main {
    public static void main(String[] args) {

        try {
            // Creating objects - demonstrates CLASSES AND OBJECTS
            Student student1 = new Student("Arun", 20, "B.Sc Computer Science", 87.5);
            Employee employee1 = new Employee("Divya", 28, "Software Development", 45000);

            System.out.println("---- Student Details ----");
            student1.displayRole();
            student1.displayInfo();
            student1.displayInfo("Hello");

            System.out.println("\n---- Employee Details ----");
            employee1.displayRole();
            employee1.displayInfo();

            // Demonstrating POLYMORPHISM using parent reference
            System.out.println("\n---- Polymorphism Demo ----");
            Person person; // Parent class reference

            person = student1;
            person.displayRole();   // calls Student's version

            person = employee1;
            person.displayRole();   // calls Employee's version

            // Demonstrating EXCEPTION HANDLING with invalid age
            System.out.println("\n---- Exception Handling Demo ----");
            Student invalidStudent = new Student("Test", -5, "B.Com", 60);

        } catch (InvalidAgeException e) {
            System.out.println("Error occurred: " + e.getMessage());
        }
    }
}
