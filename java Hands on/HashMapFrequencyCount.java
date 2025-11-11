import java.util.*;
public class HashMapFrequencyCount {
    public static void main(String[] args) {
        String text = "apple banana apple orange banana apple";
        String[] words = text.split(" ");
        HashMap<String, Integer> map = new HashMap<>();
        for (String w : words)
            map.put(w, map.getOrDefault(w, 0) + 1);
        System.out.println("Word Frequencies: " + map);
    }
}
