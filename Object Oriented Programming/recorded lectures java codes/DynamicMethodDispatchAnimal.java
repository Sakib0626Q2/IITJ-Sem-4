class DynamicMethodDispatchAnimal {

    void sound() {
        System.out.println("Animal Sound");
    }
}

class Dog extends DynamicMethodDispatchAnimal {

    @Override
    void sound() {
        System.out.println("Dog Barks");
    }
}

class Cat extends DynamicMethodDispatchAnimal {

    @Override
    void sound() {
        System.out.println("Cat Meows");
    }
}

public class Test {

    public static void main(String[] args) {

        Animal obj;

        obj = new Dog();
        obj.sound();

        obj = new Cat();
        obj.sound();
    }
}