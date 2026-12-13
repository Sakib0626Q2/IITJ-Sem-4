class ConstructorOverloadingRectangle {

    int length;
    int width;

    // Constructor 1: No parameters
    ConstructorOverloadingRectangle() {
        length = 1;
        width = 1;
    }

    // Constructor 2: Two parameters
    ConstructorOverloadingRectangle(int l, int w) {
        length = l;
        width = w;
    }

    void area() {
        System.out.println(length * width);
    }

    public static void main(String args[]) {

        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5, 4);

        r1.area();
        r2.area();
    }
}