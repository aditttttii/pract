import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class Main {
    public static void main(String[] args) {


        //1
        HashMap<String, Integer> students = new HashMap<>();
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        System.out.println("Students and scores: " + students);
        System.out.println("Size: " + students.size());


        //2
        HashMap<String, Integer> students2 = new HashMap<>();
        students2.put("Aida", 85);
        students2.put("Dana", 77);
        if (students2.containsKey("Aida")) {
            System.out.println("Aida's score is: " + students2.get("Aida"));
        } else {
            System.out.println("Aida not found");
        }
        if (students2.containsKey("Mira")) {
            System.out.println("Mira's score is: " + students2.get("Mira"));
        } else {
            System.out.println("Mira not found");
        }


        //3
        HashMap<String, Integer> students3 = new HashMap<>();
        students3.put("Aida", 85);
        students3.put("Dana", 77);
        Integer oldScore = students3.put("Dana", 80);
        System.out.println("Old Dana's score: " + oldScore);
        System.out.println("Updated map: " + students3);


        //4
        HashMap<String, Integer> students4 = new HashMap<>();
        students4.put("Aida", 85);
        students4.put("Azat", 92);
        students4.put("Dana", 80);
        Integer removedAzat = students4.remove("Azat");
        if (removedAzat != null) {
            System.out.println("Azat was removed successfully");
        } else {
            System.out.println("Azat was not found");
        }
        Integer removedNon = students4.remove("NonExisting");
        if (removedNon != null) {
            System.out.println("NonExisting was removed successfully");
        } else {
            System.out.println("NonExisting was not found");
        }
        System.out.println("Final map: " + students4);


        //5

        HashMap<String, Integer> students5 = new HashMap<>();
        students5.put("Aida", 85);
        students5.put("Dana", 80);
        System.out.println("Is map empty before clear? " + students5.isEmpty());
        students5.clear();
        System.out.println("Is map empty after clear? " + students5.isEmpty());
        students5.put("Azat", 92);
        students5.put("Dana", 80);
        System.out.println("Map after re-insert: " + students5);


        //6
        HashMap<String, Integer> students6 = new HashMap<>();
        students6.put("Aida", 85);
        students6.put("Dana", 80);
        int scoreAida = students6.getOrDefault("Aida", -1);
        if (scoreAida == -1) {
            System.out.println("Aida: Not found");
        } else {
            System.out.println("Aida's score: " + scoreAida);
        }
        int scoreMira = students6.getOrDefault("Mira", -1);
        if (scoreMira == -1) {
            System.out.println("Mira: Not found");
        } else {
            System.out.println("Mira's score: " + scoreMira);
        }
        int scoreAzat = students6.getOrDefault("Azat", -1);
        if (scoreAzat == -1) {
            System.out.println("Azat: Not found");
        } else {
            System.out.println("Azat's score: " + scoreAzat);
        }


        //7
        HashMap<String, Integer> students7 = new HashMap<>();
        students7.put("Aida", 85);
        students7.put("Dana", 80);
        students7.putIfAbsent("Aida", 90);
        students7.putIfAbsent("Mira", 88);
        System.out.println("Map after putIfAbsent: " + students7);



        //8
        HashMap<String, Integer> students8 = new HashMap<>();
        students8.put("Aida", 85);
        students8.put("Dana", 80);
        boolean replaced = students8.replace("Aida", 85, 86);
        System.out.println("Conditional replace success: " + replaced);
        System.out.println("Map: " + students8);
        Integer oldValue = students8.replace("Aida", 91);
        System.out.println("Old value: " + oldValue);
        System.out.println("Map after replace: " + students8);
        Integer missing = students8.replace("Mira", 100);
        if (missing == null) {
            System.out.println("Mira not found, nothing replaced");
        }
        System.out.println("Final map: " + students8);


        //9
        HashMap<String, Integer> students9 = new HashMap<>();
        students9.put("Aida", 85);
        students9.put("Azat", 92);
        students9.put("Dana", 77);
        students9.put("Mira", 88);
        System.out.println("Keys:");
        for (String name : students9.keySet()) {
            System.out.println(name);
        }
        System.out.println("Values:");
        for (Integer score : students9.values()) {
            System.out.println(score);
        }
        System.out.println("Entries:");
        for (Map.Entry<String, Integer> entry : students9.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }


        //10
        HashMap<String, Integer> students10 = new HashMap<>();
        students10.put("Aida", 85);
        students10.put("Azat", 92);
        students10.put("Dana", 77);
        students10.put("Mira", 88);
        int count = 0;
        for (Integer score : students10.values()) {
            if (score >= 80) {
                count++;
            }
        }
        System.out.println("Students with score ≥ 80: " + count);


        //11
        HashMap<String, Integer> students11 = new HashMap<>();
        students11.put("Aida", 85);
        students11.put("Azat", 92);
        students11.put("Dana", 77);
        students11.put("Mira", 88);
        int maxScore = 0;
        String topStudent = "";
        for (Map.Entry<String, Integer> entry : students11.entrySet()) {
            if (entry.getValue() > maxScore) {
                maxScore = entry.getValue();
                topStudent = entry.getKey();
            }
        }
        System.out.println("Top student: " + topStudent);
        System.out.println("Max score: " + maxScore);


        //12
        String text = "Java is fun and Java is powerful and fun";
        text = text.toLowerCase();
        String[] words = text.split(" ");
        HashMap<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            if (wordCount.containsKey(word)) {
                wordCount.put(word, wordCount.get(word) + 1);
            } else {
                wordCount.put(word, 1);
            }
        }
        System.out.println("Word frequency: " + wordCount);


        //13
        String text13 = "Mississippi".toLowerCase();
        HashMap<Character, Integer> charCount = new HashMap<>();
        for (char c : text.toCharArray()) {
            if (charCount.containsKey(c)) {
                charCount.put(c, charCount.get(c) + 1);
            } else {
                charCount.put(c, 1);
            }
        }
        System.out.println("Character frequency: " + charCount);
        char maxChar = ' ';
        int max = 0;
        for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                maxChar = entry.getKey();
            }
        }
        System.out.println("Most frequent char: " + maxChar);
        System.out.println("Count: " + max);


        //14
        String[] words14 = {"hi", "book", "java", "sun", "loop", "map"};
        HashMap<Integer, ArrayList<String>> map = new HashMap<>();
        for (String word14 : words14) {
            int length = word14.length();
            map.computeIfAbsent(length, k -> new ArrayList<>()).add(word14);
        }
        System.out.println("Grouped by length: " + map);



        //15
        String text15 = "swiss";
        HashMap<Character, Integer> count15 = new HashMap<>();
        for (char c : text.toCharArray()) {
            count15.put(c, count15.getOrDefault(c, 0) + 1);
        }
        Character result = null;
        for (char c : text.toCharArray()) {
            if (count15.get(c) == 1) {
                result = c;
                break;
            }
        }
        if (result != null) {
            System.out.println("First non-repeating character: " + result);
        } else {
            System.out.println("None");
        }


        //16
        int[] nums16 = {2, 7, 11, 15};
        int target = 9;
        HashMap<Integer, Integer> map16 = new HashMap<>();
        for (int i = 0; i < nums16.length; i++) {
            int complement = target - nums16[i];
            if (map16.containsKey(complement)) {
                System.out.println("Indices: " + map16.get(complement) + " and " + i);
                break;
            }
            map16.put(nums16[i], i);
        }


        //17
        String[] words17 = {"apple", "banana", "apple", "orange", "banana", "kiwi"};
        HashMap<String, Integer> count17 = new HashMap<>();
        for (String word : words) {
            count17.put(word, count17.getOrDefault(word, 0) + 1);
        }
        System.out.println("Unique items:");
        for (Map.Entry<String, Integer> entry : count17.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println(entry.getKey());
            }
        }
        System.out.println("Duplicated items:");
        for (Map.Entry<String, Integer> entry : count17.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " = " + entry.getValue());
            }
        }


        //18
        HashMap<String, Integer> map1 = new HashMap<>();
        map1.put("Aida", 85);
        map1.put("Dana", 80);
        map1.put("Azat", 92);
        HashMap<String, Integer> map2 = new HashMap<>();
        map2.put("Azat", 92);
        map2.put("Dana", 80);
        map2.put("Aida", 85);

        System.out.println("map1.equals(map2)? " + map1.equals(map2));
        System.out.println("map1.hashCode(): " + map1.hashCode());
        System.out.println("map2.hashCode(): " + map2.hashCode());


        //19
        HashMap<String, Integer> students19 = new HashMap<>();
        students19.put("Aida", 85);
        students19.put("Azat", 50);
        students19.put("Dana", 45);
        students19.put("Mira", 90);
        students.entrySet().removeIf(entry -> entry.getValue() < 60);
        System.out.println("After removing scores < 60: " + students);



        //20
        Map<String, Integer> scores1 = new HashMap<>();
        scores1.put("Aida", 40);
        scores1.put("Azat", 35);
        scores1.put("Dana", 50);
        Map<String, Integer> scores2 = new HashMap<>();
        scores2.put("Azat", 10);
        scores2.put("Dana", 5);
        scores2.put("Mira", 45);
        for (Map.Entry<String, Integer> entry : scores2.entrySet()) {
            scores1.merge(entry.getKey(), entry.getValue(), Integer::sum);
        }
        System.out.println("Merged scores: " + scores1);


        //21
        Map<String, Integer> students21 = new HashMap<>();
        students21.put("Aida", 85);
        students21.put("Azat", 80);
        students21.put("Dana", 85);
        students21.put("Mira", 80);
        Map<Integer, ArrayList<String>> inverted = new HashMap<>();
        for (Map.Entry<String, Integer> entry : students21.entrySet()) {
            int score = entry.getValue();
            String name = entry.getKey();
            inverted.computeIfAbsent(score, k -> new ArrayList<>()).add(name);
        }
        System.out.println("Inverted map (score → students): " + inverted);



        //22
        String text22 = "azat apple azat dana alina azat apple";
        String[] words22 = text22.split(" ");
        HashMap<String, Integer> freq = new HashMap<>();
        for (String w : words22) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }
        String top1 = "", top2 = "";
        int max1 = 0, max2 = 0;
        for (var e : freq.entrySet()) {
            int v = e.getValue();
            String key = e.getKey();
            if (v > max1) { max2 = max1; top2 = top1; max1 = v; top1 = key; }
            else if (v > max2) { max2 = v; top2 = key; }
        }
        System.out.println("Top 2 frequent words:");
        System.out.println(top1 + " = " + max1);
        System.out.println(top2 + " = " + max2);
    }
}