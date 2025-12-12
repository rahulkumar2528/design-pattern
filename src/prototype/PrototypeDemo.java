package prototype;

public class PrototypeDemo {
    public static void main(String[] args) {
        // Original object (the prototype)
        Circle originalCircle = new Circle("Red", 10);
        System.out.println("Original: " + originalCircle); // Output: Original: Circle [color=Red, radius=10]

        // Clone the object to create a new instance
        Circle clonedCircle = (Circle) originalCircle.clone();
        clonedCircle.setColor("Blue"); // Modify the clone without affecting the original

        System.out.println("Cloned: " + clonedCircle);     // Output: Cloned: Circle [color=Blue, radius=10]
        System.out.println("Original after clone modification: " + originalCircle); // Output: Original after clone modification: Circle [color=Red, radius=10]

        // Verify they are different objects in memory
        System.out.println("Are they the same object? " + (originalCircle == clonedCircle)); // Output: Are they the same object? false
    }
}
