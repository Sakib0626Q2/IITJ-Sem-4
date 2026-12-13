class MultilevelInheritanceAnimal {

    void eat() {
        System.out.println("Animal Eats");
    }
}

class Dog extends MultilevelInheritanceAnimal {

    void bark() {
        System.out.println("Dog Barks");
    }
}

class Puppy extends Dog {

    void weep() {
        System.out.println("Puppy Weeps");
    }

    public static void main(String[] args) {

        Puppy p = new Puppy();

        p.eat();
        p.bark();
        p.weep();
    }
}