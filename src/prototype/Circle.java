package prototype;

public class Circle implements Prototype{

	private String color;
    private int radius;

    public Circle(String color, int radius) {
        this.color = color;
        this.radius = radius;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String toString() {
        return "Circle [color=" + color + ", radius=" + radius + "]";
    }
	
	@Override
    public Prototype clone() {
        try {
            // Using super.clone() for basic shallow copy
            return (Circle) super.clone();
        } catch (CloneNotSupportedException e) {
            // Handle the exception (e.g., log it or throw a runtime exception)
            throw new RuntimeException("Cloning not supported", e);
        }
    }
}
