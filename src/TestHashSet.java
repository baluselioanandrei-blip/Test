import java.util.Iterator;
import java.util.*;

public class TestHashSet {

    public static void main(String[] args) {

        HashSet<String> set = new HashSet<String>();

        set.add("Mango");// Duplicate will not be added
        set.add("Kiwi");
        set.add("Orange");
        set.add("Banana");
        set.add("Apple");
        set.add("Pear");

        System.out.println(set);

        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());

        }
    }
}
