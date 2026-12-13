class MethodCalculator {

    int add(int a, int b) {
        return a + b;
    }

    public static void main(String args[]) {

        MethodCalculator c = new MethodCalculator();

        System.out.println(c.add(5, 3));
    }
}