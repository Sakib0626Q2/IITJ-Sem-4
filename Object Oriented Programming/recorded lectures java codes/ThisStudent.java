class ThisStudent {

    int id;

    ThisStudent(int id) {
        this.id = id;
    }

    void display() {
        System.out.println(id);
    }

    public static void main(String args[]) {

        ThisStudent s = new ThisStudent(101);
        s.display();
    }
}