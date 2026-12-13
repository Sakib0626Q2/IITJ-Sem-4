
class Box<T> {
    T value;

    void set(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}

class Demo {
    public static void main(String args[]) {

        Box<Integer> b = new Box<>();

        b.set(100);

        System.out.println(b.get());
    }
}
