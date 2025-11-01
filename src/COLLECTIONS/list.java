package COLLECTIONS;
import java.util.*;

public class list {
    public static void main(String[] args) {

        // ARRAYLIST
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Mahindra");
        cars.add("BMW");
        cars.add("Thar");
        cars.add("Tata");
        cars.add("Ford");

        System.out.println("Original ArrayList: " + cars);

        // loop through ArrayList
        for (String i : cars) {
            System.out.println("Car name: " + i);
        }

        // Using ArrayList methods
        System.out.println("\nFirst element: " + cars.get(0));
        cars.set(0, "Rolls Royce");
        System.out.println("After set(): " + cars);
        cars.remove(4);
        System.out.println("After remove(): " + cars);
        System.out.println("ArrayList size: " + cars.size());

        // LINKEDLIST
        LinkedList<String> flowers = new LinkedList<String>();
        flowers.add("Lotus");
        flowers.add("Jasmine");
        flowers.add("Sunflower");
        flowers.add("Rose");
        flowers.add("Hibiscus");

        System.out.println("\nOriginal LinkedList: " + flowers);

        flowers.set(0, "Lily");
        flowers.remove(4);

        System.out.println("After modifications: " + flowers);
        System.out.println("LinkedList size: " + flowers.size());
    }
}
/*OUTPUT:

Original ArrayList: [Mahindra, BMW, Thar, Tata, Ford]
Car name: Mahindra
Car name: BMW
Car name: Thar
Car name: Tata
Car name: Ford

First element: Mahindra
After set(): [Rolls Royce, BMW, Thar, Tata, Ford]
After remove(): [Rolls Royce, BMW, Thar, Tata]
ArrayList size: 4

Original LinkedList: [Lotus, Jasmine, Sunflower, Rose, Hibiscus]
After modifications: [Lily, Jasmine, Sunflower, Rose]
LinkedList size: 4

Process finished with exit code 0

 */