public class inhertance{
    // Parent class
    static class Vehicle {
        public void drive() {
            System.out.println("Vehicle is moving...");
        }
    }

    // Child class inherits from Vehicle
    static class Car extends Vehicle {
        public void drive() {
            System.out.println("Car is running smoothly...");
        }
    }

    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        Car c = new Car();

        v.drive();  // Calls parent method
        c.drive();  // Calls child method
    }
}


