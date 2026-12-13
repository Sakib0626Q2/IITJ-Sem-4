class MatchCatchBlocksDemo {

    public static void main(String args[]) {

        try {

            int arr[] = new int[5];

            arr[10] = 100;

            int x = 10 / 0;

        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }

        catch (ArithmeticException e) {
            System.out.println("Division error");
        }
    }
}