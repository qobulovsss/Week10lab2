
public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle("Red", 5.0),
                new Rectangle("Blue", 4.0, 6.0),
                new Triangle("Green", 3.0, 4.0, 5.0),
                new Circle("Yellow", 3.5),
                new Rectangle("Purple", 7.0, 2.5),
                new Triangle("Orange", 5.0, 5.0, 6.0),
                new Circle("Pink", 2.8)
        };
        System.out.println("Shape Hierarchy Demo");
        System.out.println("=" .repeat(50));
        System.out.printf("%-10s %-10s %-10s %-10s%n", "Type", "Color", "Area", "Perimeter");
        System.out.println("-".repeat(50));

        for (Shape shape : shapes) {
            shape.displayInfo();
        }

        System.out.println("=".repeat(50));
        Shape largest = Shape.findLargest(shapes);
        if (largest != null) {
            System.out.println("Shape with largest area:");
            largest.displayInfo();
        }
        double totalArea = Shape.totalArea(shapes);
        System.out.printf("Total combined area of all shapes: %.2f%n", totalArea);
    }
}