class Package2Student {

    private int rollNO;
    private String name;

    public void setRollNo(int rollNo) {
        this.rollNO = rollNo;
    }

    public int getRollNO() {
        return rollNO;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static void main(String[] args) {

        Package2Student s = new Package2Student();

        s.setRollNo(101);
        s.setName("Rahul");

        System.out.println("Roll No: " + s.getRollNO());
        System.out.println("Name: " + s.getName());
    }
}