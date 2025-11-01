package COLLECTIONS;
import java.util.*;

public class set{
    public static void main(String[] args) {

        // 🔹 HASHSET – No order, no duplicates
        HashSet<String> cars = new HashSet<String>();
        cars.add("Mahindra");
        cars.add("BMW");
        cars.add("Tata");
        cars.add("Ford");
        cars.add("BMW"); // duplicate ignored
        System.out.println("HashSet (no order, no duplicates): " + cars);
        System.out.println("Size of HashSet: " + cars.size());
        cars.remove("Ford");
        System.out.println("After removing Ford: " + cars);
        System.out.println();

        // 🔹 LINKEDHASHSET – Maintains insertion order
        LinkedHashSet<String> flowers = new LinkedHashSet<String>();
        flowers.add("Lotus");
        flowers.add("Jasmine");
        flowers.add("Sunflower");
        flowers.add("Rose");
        flowers.add("Hibiscus");
        System.out.println("LinkedHashSet (insertion order maintained): " + flowers);
        flowers.remove("Rose");
        System.out.println("After removing Rose: " + flowers);
        System.out.println("Size of LinkedHashSet: " + flowers.size());
        System.out.println();

        // 🔹 TREESET – Automatically sorts elements (ascending)
        TreeSet<String> fruits = new TreeSet<String>();
        fruits.add("Mango");
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Apple"); // duplicate ignored
        System.out.println("TreeSet (sorted order): " + fruits);
        fruits.remove("Orange");
        System.out.println("After removing Orange: " + fruits);
        System.out.println("Size of TreeSet: " + fruits.size());
        System.out.println();

        // 🔹 Looping through all sets
        System.out.println("Looping through each set:");
        System.out.println("Cars (HashSet):");
        for (String c : cars) System.out.println(" - " + c);

        System.out.println("Flowers (LinkedHashSet):");
        for (String f : flowers) System.out.println(" - " + f);

        System.out.println("Fruits (TreeSet):");
        for (String t : fruits) System.out.println(" - " + t);
    }
}
/*oUTPUT:
"C:\Program Files\Java\jdk-17\bin\java.exe" "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.2.1\lib\idea_rt.jar=54276" -Dfile.encoding=UTF-8 -classpath "C:\DGS SOFTWARE FOR IT\final\out\production\final" COLLECTIONS.set
HashSet (no order, no duplicates): [Mahindra, Ford, BMW, Tata]
Size of HashSet: 4
After removing Ford: [Mahindra, BMW, Tata]

LinkedHashSet (insertion order maintained): [Lotus, Jasmine, Sunflower, Rose, Hibiscus]
After removing Rose: [Lotus, Jasmine, Sunflower, Hibiscus]
Size of LinkedHashSet: 4

TreeSet (sorted order): [Apple, Banana, Mango, Orange]
After removing Orange: [Apple, Banana, Mango]
Size of TreeSet: 3

Looping through each set:
Cars (HashSet):
 - Mahindra
 - BMW
 - Tata
Flowers (LinkedHashSet):
 - Lotus
 - Jasmine
 - Sunflower
 - Hibiscus
Fruits (TreeSet):
 - Apple
 - Banana
 - Mango

Process finished with exit code 0

 */