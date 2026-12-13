public class Puppy extends Dog {

    public Puppy(int age) {
        super("Canine", age);
    }

    @Override
    public void makeSound() {
        System.out.println("Puppy yips");
    }

    public void weep() {
        System.out.println("Puppy weeps");
    }
}