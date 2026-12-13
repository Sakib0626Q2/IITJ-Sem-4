class SuperKeywordAnimal {

    String name = "Animal";
}

class Dog extends SuperKeywordAnimal {

    String name = "Dog";

    void display() {
        System.out.println(super.name);
        System.out.println(name);
    }

    public static void main(String[] args) {

        Dog d = new Dog();

        d.display();
    }
}