public class Dog extends Animal {

    public Dog(String species, int age) {
        super(species, age);
    }

    @Override
    public void makeSound() {
        super.makeSound();
        System.out.println("Dog barks");
    }
}