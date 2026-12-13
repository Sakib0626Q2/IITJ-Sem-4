public class RectangleDemo {

    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(4.0);
        Rectangle r3 = new Rectangle(5.0, 3.0);

        System.out.println("Area of r1: " + r1.computeArea());
        System.out.println("Area of r2: " + r2.computeArea());
        System.out.println("Area of r3: " + r3.computeArea());
    }
}