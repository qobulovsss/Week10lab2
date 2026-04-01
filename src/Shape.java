
public abstract class Shape {
    protected String color;
    public Shape(String color) {
        this.color = color;
    }
    public abstract double getArea();
    public abstract double getPerimeter();
    public void displayInfo() {
        System.out.printf("%-10s %-10s %-10.2f %-10.2f%n",
                getClass().getSimpleName(), color, getArea(), getPerimeter());
    }
    public static Shape findLargest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) {
            return null;
        }

        Shape largest = shapes[0];
        for (int i = 1; i < shapes.length; i++) {
            if (shapes[i].getArea() > largest.getArea()) {
                largest = shapes[i];
            }
        }
        return largest;
    }
    public static double totalArea(Shape[] shapes) {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.getArea();
        }
        return total;
    }
}