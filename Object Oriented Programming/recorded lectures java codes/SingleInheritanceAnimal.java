class SingleInheritanceAnimal {

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends SingleInheritanceAnimal {

    void bark() {
        System.out.println("Dog is barking");
    }

    public static void main(String[] args) {

        Dog d = new Dog();

        d.eat();
        d.bark();
    }
}