class HerarchialInheritanceAnimal {

    void eat() {
        System.out.println("Eating");
    }
}

class Dog extends HerarchialInheritanceAnimal {

    void bark() {
        System.out.println("Barking");
    }
}

class Cat extends HerarchialInheritanceAnimal {

    void meow() {
        System.out.println("Meowing");
    }

    public static void main(String[] args) {

        Dog d = new Dog();
        Cat c = new Cat();

        d.eat();
        d.bark();

        c.eat();
        c.meow();
    }
}