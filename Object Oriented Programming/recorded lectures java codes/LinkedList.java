
import java.util.*;

class LinkedListDemo {
    public static void main(String args[]) {

        LinkedList<String> list = new LinkedList<>();

        list.add("Java");
        list.add("Python");
        list.add("C++");

        System.out.println(list);

        list.addFirst("HTML");

        System.out.println(list);
    }
}
