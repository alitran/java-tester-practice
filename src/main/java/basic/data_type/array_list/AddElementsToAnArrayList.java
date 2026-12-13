package basic.data_type.array_list;

import java.util.ArrayList;

public class AddElementsToAnArrayList {

    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        // Add fruits to the list
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Date");
        fruits.add("Elderberry");

        // Print the list
        System.out.println("Fruits: " + fruits);
    }

}
