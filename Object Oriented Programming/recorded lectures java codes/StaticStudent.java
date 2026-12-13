class StaticStudent {

    int roll;
    String name;

    static String college = "IIT Jodhpur";

    void display() {
        System.out.println(roll + " " + name + " " + college);
    }

    public static void main(String args[]) {

        StaticStudent s1 = new StaticStudent();
        StaticStudent s2 = new StaticStudent();

        s1.roll = 1;
        s1.name = "Amit";

        s2.roll = 2;
        s2.name = "Neha";

        s1.display();
        s2.display();
    }
}