
import java.util.*;

class HashMapDemo {
    public static void main(String args[]) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(101, "Rahul");
        map.put(102, "Amit");
        map.put(103, "Neha");

        System.out.println(map);

        System.out.println(map.get(101));
    }
}
