public class classex{

// Define a class
static class Student {
    // Attributes (data members)
    String name;
    int age;
    String course;

    // Method (behavior)
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println("---------------------");
    }
}

// Main class
public static void main(String[] args) {
    // Create first object of Student
    Student s1 = new Student();
    s1.name = "Rahul";
    s1.age = 20;
    s1.course = "Computer Science";

    // Create second object of Student
    Student s2 = new Student();
    s2.name = "Priya";
    s2.age = 22;
    s2.course = "Mechanical Engineering";

    // Call methods using objects
    s1.displayInfo();
    s2.displayInfo();
}

        
}