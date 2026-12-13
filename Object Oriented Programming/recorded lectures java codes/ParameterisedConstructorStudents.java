class ParameterisedConstructorStudents {

    int id;
    String name;

    ParameterisedConstructorStudents(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println(id + " " + name);
    }

    public static void main(String args[]) {

        ParameterisedConstructorStudents s = new ParameterisedConstructorStudents(101, "Rahul");
        s.display();
    }
}