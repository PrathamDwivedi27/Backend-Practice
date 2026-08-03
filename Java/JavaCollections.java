import java.util.ArrayList;
import java.util.Collections;

public class JavaCollections {
    public static void main(String[] args){
        ArrayList<Integer> numbers= new ArrayList<>();

        // adding
        numbers.add(20);
        numbers.add(30);
        numbers.add(2,50);

        // accessing
        int firstNumber = numbers.get(0);
        int size = numbers.size();

        // removing
        numbers.remove(0);
        numbers.remove(Integer.valueOf(50));    // removes value directly

        // checking
        boolean containsThirty = numbers.contains(30);
        boolean empty = numbers.isEmpty();
        int check = numbers.indexOf(60);

        System.out.println("First number: " + firstNumber);
        System.out.println("Size: " + size);
        System.out.println("Contains 30: " + containsThirty);
        System.out.println("check "+check);

        for(int val:numbers){
            System.out.println(val);
        }

        // Sorting
        Collections.sort(numbers);  // ascending order
        Collections.sort(numbers, Collections.reverseOrder());
    }
}
