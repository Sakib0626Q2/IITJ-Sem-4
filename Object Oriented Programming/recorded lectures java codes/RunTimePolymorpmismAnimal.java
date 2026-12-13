class RunTimePolymorphismAnimal {

    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends RunTimePolymorphismAnimal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class RunTimePolymorphismDemo {

    public static void main(String[] args) {

        RunTimePolymorphismAnimal a = new Dog();

        a.sound();
    }
}