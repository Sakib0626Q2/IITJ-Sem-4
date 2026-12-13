public class Rectangle {

    private double length;
    private double width;

    // Default constructor
    public Rectangle() {
        this(1.0, 1.0);
    }

    // Single-parameter constructor
    public Rectangle(double side) {
        this(side, side);
    }

    // Two-parameter constructor
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Compute area
    public double computeArea() {
        return length * width;
    }

    // Getter for length
    public double getLength() {
        return length;
    }

    // Setter for length
    public void setLength(double length) {
        if (length >= 0) {
            this.length = length;
        } else {
            throw new IllegalArgumentException("Length cannot be negative");
        }
    }

    // Getter for width
    public double getWidth() {
        return width;
    }

    // Setter for width
    public void setWidth(double width) {
        if (width >= 0) {
            this.width = width;
        } else {
            throw new IllegalArgumentException("Width cannot be negative");
        }
    }
}