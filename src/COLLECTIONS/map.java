package COLLECTIONS;

import java.util.HashMap;

public class map {


    public class HashMapMethods {
        public static void main(String[] args) {
            HashMap<Integer, String> map = new HashMap<>();
            map.put(1, "Apple");
            map.put(2, "Banana");
            map.put(3, "Cherry");
            map.put(4, "Mango");
            System.out.println("Initial HashMap: " + map);

            System.out.println("Value at key 2: " + map.get(2));
            System.out.println("Contains key 3? " + map.containsKey(3));
            System.out.println("Contains value 'Grapes'? " + map.containsValue("Grapes"));

            map.replace(4, "Papaya");
            System.out.println("After replace(): " + map);

            map.remove(3);
            System.out.println("After remove(): " + map);

            System.out.println("Size of HashMap: " + map.size());
            System.out.println("Is HashMap empty? " + map.isEmpty());
            System.out.println("Keys: " + map.keySet());
            System.out.println("Values: " + map.values());
            System.out.println("Entries: " + map.entrySet());

            System.out.println("\nIterating using forEach():");
            map.forEach((key, value) -> {
                System.out.println(key + " => " + value);
            });

            map.putIfAbsent(5, "Grapes");
            map.putIfAbsent(2, "Orange");
            System.out.println("After putIfAbsent(): " + map);

            HashMap<Integer, String> clonedMap = (HashMap<Integer, String>) map.clone();
            System.out.println("Cloned HashMap: " + clonedMap);

            map.clear();
            System.out.println("After clear(): " + map);
        }
    }

}
/*output

Initial HashMap: {1=Apple, 2=Banana, 3=Cherry, 4=Mango}
Value at key 2: Banana
Contains key 3? true
Contains value 'Grapes'? false
After replace(): {1=Apple, 2=Banana, 3=Cherry, 4=Papaya}
After remove(): {1=Apple, 2=Banana, 4=Papaya}
Size of HashMap: 3
Is HashMap empty? false
Keys: [1, 2, 4]
Values: [Apple, Banana, Papaya]
Entries: [1=Apple, 2=Banana, 4=Papaya]

Iterating using forEach():
1 => Apple
2 => Banana
4 => Papaya
After putIfAbsent(): {1=Apple, 2=Banana, 4=Papaya, 5=Grapes}
Cloned HashMap: {1=Apple, 2=Banana, 4=Papaya, 5=Grapes}
After clear(): {}

 */