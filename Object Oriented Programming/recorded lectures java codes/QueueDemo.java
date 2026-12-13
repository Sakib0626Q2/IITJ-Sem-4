
import java.util.*;

class QueueDemo {
    public static void main(String args[]) {

        Queue<String> q = new LinkedList<>();

        q.add("A");
        q.add("B");
        q.add("C");

        System.out.println(q);

        System.out.println(q.peek());

        q.remove();

        System.out.println(q);
    }
}
