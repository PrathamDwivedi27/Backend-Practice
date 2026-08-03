
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeMap;

public class HashMapCollections {
    public static void main(String[] args){
        HashMap<String, Integer> mpp=new HashMap<>();

         // adding/updating
         mpp.put("Alice", 20);
         mpp.put("Bob", 50);
         mpp.put("Alice", 30); // updates value for key "Alice"

         // accessing
         mpp.get("Alice");
         mpp.getOrDefault("Charlie", 0);        // if not found then default

         // checking
         mpp.containsKey("Alice");
         mpp.containsValue(50);
         mpp.size();

         // removing
         mpp.remove("Bob");

         // Iterating 3 ways
         // -> just keys
         for(String key: mpp.keySet()){
            System.out.println(key);
         }

         // -> just values
         for(int val: mpp.values()){
            System.out.println(val);
         }

         // ->both
         for(var it:mpp.entrySet()){
            System.out.println(it.getKey() + " " + it.getValue());
         }

         for(Map.Entry<String, Integer> it:mpp.entrySet()){
            System.out.println(it.getKey() + " " + it.getValue());
         }


         // LLD use case for frequency
        String[] words = {"apple", "banana", "apple", "cherry", "banana", "apple"};
        HashMap<String, Integer> freq = new HashMap<>();

        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        // {"apple"=3, "banana"=2, "cherry"=1}



        // HashSet


        HashSet<String> visited = new HashSet<>();

        visited.add("Alice");
        visited.add("Bob");
        visited.add("Alice");   // duplicate — silently ignored

        visited.size();              // 2, not 3
        visited.contains("Alice");   // true  ← O(1) lookup, this is the power
        visited.remove("Bob");

        // Iterating
        for (String name : visited) {
            System.out.println(name);  // order is NOT guaranteed
        }



        // Sorted HashMap=> TreeMap

        TreeMap<String, Integer> map = new TreeMap<>();
        map.put("Banana", 2);
        map.put("Apple", 5);
        map.put("Cherry", 1);

        // Iterates in alphabetical order of keys
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println(e.getKey());  // Apple, Banana, Cherry
        }

        map.firstKey();   // "Apple"
        map.lastKey();


    }
}
