package interview.collections;

import java.util.HashMap;
import java.util.Map;

public class MapQuestion {

    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();

        map.put("one", 1);
        map.put("two", 2);
        map.put("three", 3);

        System.out.println(map.get("two"));

        map.put("two", 4);

        System.out.println(map.get("two"));

        System.out.println(map.get("four"));

    }
}
