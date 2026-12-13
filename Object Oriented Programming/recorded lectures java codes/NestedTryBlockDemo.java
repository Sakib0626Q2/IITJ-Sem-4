class NestedTryBlockDemo {

    public static void main(String args[]) {

        try {

            try {
                int x = 10 / 0;
            }

            catch (ArithmeticException e) {
                System.out.println("Inner Exception");
            }

        }

        catch (Exception e) {
            System.out.println("Outer Exception");
        }
    }
}