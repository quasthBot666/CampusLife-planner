import java.util.*;

public class Map_assignment {
    public static void main(String[] args) {
        // 1. Create and Put
        Map<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        map.put("Azat", 92);
        map.put("Dana", 77);
        System.out.println("1. " + map + ", size=" + map.size());

        // 2. Get and contains key
        System.out.println("2. Aida=" + map.get("Aida") + ", Mira=" + map.get("Mira"));
        System.out.println("   Mira exists? " + map.containsKey("Mira"));

        // 3. Update
        System.out.println("3. Old Dana=" + map.put("Dana", 80) + ", new=" + map);

        // 4. Remove
        System.out.println("4. Removed Azat? " + (map.remove("Azat") != null));
        System.out.println("   Removed fake? " + (map.remove("xxx") != null));

        // 5. is empty and clear
        System.out.println("5. Empty? " + map.isEmpty());
        map.clear();
        System.out.println("   After clear: " + map.isEmpty());

        // 6. get or default
        map.put("Aida", 85);
        int score = map.getOrDefault("Mira", -1);
        System.out.println("6. Mira: " + (score == -1 ? "Not found" : score));

        // 7. put if absent
        map.putIfAbsent("Aida", 90);
        map.putIfAbsent("Mira", 88);
        System.out.println("7. " + map);

        // 8. replace
        map.replace("Aida", 85, 86);
        map.replace("Aida", 91);
        map.replace("Mira", 100);
        System.out.println("8. " + map);

        // 9. iterate
        System.out.print("9. Keys: " + map.keySet());
        System.out.print(", Values: " + map.values());
        System.out.println(", Entries: " + map.entrySet());

        // 10. count ≥80
        int count = 0;
        for (int v : map.values()) if (v >= 80) count++;
        System.out.println("10. Count≥80: " + count);

        // 11. find max score
        int max = -1; String name = "";
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            if (e.getValue() > max) { max = e.getValue(); name = e.getKey(); }
        }
        System.out.println("11. Max: " + name + "=" + max);

        // 12. word frequency
        String[] words = "Java is fun and Java is powerful and fun.".toLowerCase().split(" ");
        Map<String, Integer> freq = new HashMap<>();
        for (String w : words) freq.put(w, freq.getOrDefault(w, 0) + 1);
        System.out.println("12. " + freq);

        // 13. char frequency
        Map<Character, Integer> cf = new HashMap<>();
        for (char c : "Mississippi".toCharArray()) cf.put(c, cf.getOrDefault(c, 0) + 1);
        System.out.println("13. " + cf);

        // 14. group words by length
        Map<Integer, List<String>> groups = new HashMap<>();
        for (String w : new String[]{"hi","book","java","sun","loop","map"})
            groups.computeIfAbsent(w.length(), k -> new ArrayList<>()).add(w);
        System.out.println("14. " + groups);

        // 15. first non-repeating char
        String s = "swiss";
        Map<Character, Integer> counts = new HashMap<>();
        for (char c : s.toCharArray()) counts.put(c, counts.getOrDefault(c, 0) + 1);
        for (char c : s.toCharArray()) {
            if (counts.get(c) == 1) { System.out.println("15. " + c); break; }
        }

        // 16. two sum
        int[] nums = {2,7,11,15};
        Map<Integer, Integer> idx = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (idx.containsKey(9 - nums[i]))
                System.out.println("16. Indices: " + idx.get(9 - nums[i]) + "," + i);
            idx.put(nums[i], i);
        }

        // 17. detect duplicates
        String[] fruits = {"apple","banana","apple","orange","banana","kiwi"};
        freq.clear();
        for (String f : fruits) freq.put(f, freq.getOrDefault(f, 0) + 1);
        System.out.print("17. Duplicates: ");
        for (Map.Entry<String,Integer> e : freq.entrySet())
            if (e.getValue() > 1) System.out.print(e.getKey() + " ");
        System.out.println();

        // 18. equals and order
        Map<String,Integer> m1 = new HashMap<>(), m2 = new HashMap<>();
        m1.put("a",1); m1.put("b",2);
        m2.put("b",2); m2.put("a",1);
        System.out.println("18. Equal? " + m1.equals(m2));

        // 19. remove <60
        map.clear(); map.put("Aida",85); map.put("Azat",92); map.put("Dana",77);
        map.entrySet().removeIf(e -> e.getValue() < 60);
        System.out.println("19. After remove <60: " + map);

        // 20. merge scores
        Map<String,Integer> a = new HashMap<>();
        a.put("Aida",40); a.put("Azat",35); a.put("Dana",50);
        Map<String,Integer> b = new HashMap<>();
        b.put("Azat",10); b.put("Dana",5); b.put("Mira",45);
        b.forEach((k,v) -> a.merge(k, v, Integer::sum));
        System.out.println("20. Merged: " + a);

        // 21. invert
        Map<String,Integer> ss = new HashMap<>();
        ss.put("Aida",85); ss.put("Azat",85); ss.put("Dana",77);
        Map<Integer,List<String>> inv = new HashMap<>();
        ss.forEach((k,v) -> inv.computeIfAbsent(v, x -> new ArrayList<>()).add(k));
        System.out.println("21. Inverted: " + inv);

        // 22. top-K frequent words
        String[] data = {"apple","banana","potato","orange","apple","banana","kiwi","banana"};
        freq.clear();
        for (String w : data) freq.put(w, freq.getOrDefault(w, 0) + 1);
        List<Map.Entry<String,Integer>> top = new ArrayList<>(freq.entrySet());
        top.sort((x,y) -> y.getValue() - x.getValue());
        System.out.println("22. : " + top.get(0).getKey() + ", " + top.get(1).getKey());
    }
}