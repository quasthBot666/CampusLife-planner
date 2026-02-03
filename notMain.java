import java.util.*;

public class notMain {

    public static void main(String[] args) {
        // 1
        Integer[] numbers = {1, 2, 2, 3, 4, 4, 4, 5};
        HashSet<Integer> uniqueNumbers = new HashSet<>(Arrays.asList(numbers));
        System.out.println("Unique numbers: " + uniqueNumbers);
        System.out.println();

        // 2
        HashSet<String> allowedUsers = new HashSet<>();
        allowedUsers.add("Azamat");
        allowedUsers.add("Daniyar");
        allowedUsers.add("Vlad");
        allowedUsers.add("Roman");

        System.out.println("isValid('Vlad'): " + isValid(allowedUsers, "Vlad"));
        System.out.println("isValid('eve'): " + isValid(allowedUsers, "eve"));
        System.out.println();

        // 3
        HashSet<Integer> numberSet = new HashSet<>();
        numberSet.add(10);
        numberSet.add(20);
        numberSet.add(30);
        System.out.println("Size after adding: " + numberSet.size());
        numberSet.clear();
        System.out.println("isEmpty after clear: " + numberSet.isEmpty());
        System.out.println();

        // 4
        HashSet<String> names = new HashSet<>();
        names.add("Azamat");
        names.add("Vlad");
        names.add("Dastan");
        names.add("Daniyar");
        names.add("Eve");

        System.out.println("Original set: " + names);
        boolean removed = names.remove("Daniyar");
        System.out.println("Removed 'Daniyar': " + removed);
        System.out.println("After removal: " + names);

        removed = names.remove("Azamat");
        System.out.println("Removed 'Azamat': " + removed);
        System.out.println();

        // 5
        HashSet<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3));
        HashSet<Integer> set2 = new HashSet<>(Arrays.asList(3, 4, 5));
        System.out.println("Set1 before addAll: " + set1);
        set1.addAll(set2);
        System.out.println("Set1 after addAll with set2: " + set1);
        System.out.println();

        // 6
        HashSet<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        HashSet<Integer> setB = new HashSet<>(Arrays.asList(4, 5, 6, 7));
        System.out.println("SetA before removeAll: " + setA);
        setA.removeAll(setB);
        System.out.println("SetA after removeAll with setB: " + setA);
        System.out.println();

        // 7
        HashSet<String> setX = new HashSet<>(Arrays.asList("apple", "banana", "cherry", "date"));
        HashSet<String> setY = new HashSet<>(Arrays.asList("banana", "date", "potato", "melon"));
        System.out.println("SetX before retainAll: " + setX);
        setX.retainAll(setY);
        System.out.println("SetX after retainAll with setY: " + setX);
        System.out.println();

        // 8
        HashSet<String> setA2 = new HashSet<>(Arrays.asList("red", "green", "blue", "black"));
        HashSet<String> setB2 = new HashSet<>(Arrays.asList("green", "blue"));
        HashSet<String> setC2 = new HashSet<>(Arrays.asList("red", "white"));

        System.out.println("SetA: " + setA2);
        System.out.println("SetB: " + setB2);
        System.out.println("SetC: " + setC2);

        System.out.println("Does setA contain all elements of setB? " +
                (setA2.containsAll(setB2) ? "Yes! SetA contains all elements from setB" :
                        "No, some elements are missing"));
        System.out.println("Does setA contain all elements of setC? " +
                (setA2.containsAll(setC2) ? "Yes! SetA contains all elements from setC" :
                        "No, some elements are missing"));
        System.out.println();

        // 9
        String sentence = "hello world hi everyone hello world and welcome to java";
        String[] words = sentence.split(" ");
        HashSet<String> uniqueWords = new HashSet<>(Arrays.asList(words));
        System.out.println("Original sentence: " + sentence);
        System.out.println("Deduplicated words: " + uniqueWords);
        System.out.println();

        // 11
        System.out.println("11");
        Deque<Integer> queue = new ArrayDeque<>();
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        System.out.println("Peek: " + queue.peek());
        System.out.println("Poll all elements:");
        while (!queue.isEmpty()) {
            System.out.print(queue.poll() + " ");
        }
        System.out.println("\n");

        // 12
        System.out.println("12");
        Deque<String> stack = new ArrayDeque<>();
        stack.push("First");
        stack.push("Second");
        stack.push("Third");
        System.out.println("Pop all elements:");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
        System.out.println("\n");

        // 13
        System.out.println("13");
        Deque<Integer> deque1 = new ArrayDeque<>();
        deque1.addFirst(1);
        deque1.addLast(2);
        deque1.addFirst(0);
        deque1.addLast(3);
        System.out.println("Deque elements:");
        for (Integer num : deque1) {
            System.out.print(num + " ");
        }
        System.out.println("\n");

        // 14
        System.out.println("14");
        Deque<String> deque2 = new ArrayDeque<>();
        System.out.println("offerFirst 'A': " + deque2.offerFirst("A"));
        System.out.println("offerLast 'B': " + deque2.offerLast("B"));
        System.out.println("offerFirst 'C': " + deque2.offerFirst("C"));
        System.out.println("Deque: " + deque2 + "\n");

        // 15
        System.out.println("15");
        Deque<Integer> deque3 = new ArrayDeque<>();
        deque3.add(1);
        deque3.add(2);
        deque3.add(3);
        System.out.println("peek(): " + deque3.peek());
        System.out.println("peekFirst(): " + deque3.peekFirst());
        System.out.println("peekLast(): " + deque3.peekLast());

        Deque<Integer> emptyDeque = new ArrayDeque<>();
        System.out.println("Empty deque peek(): " + emptyDeque.peek());
        System.out.println("Empty deque peekFirst(): " + emptyDeque.peekFirst());
        System.out.println("Empty deque peekLast(): " + emptyDeque.peekLast());
        System.out.println();

        // 16
        System.out.println("16");
        Deque<String> deque4 = new ArrayDeque<>();
        deque4.add("One");
        deque4.add("Two");
        deque4.add("Three");
        deque4.add("Four");
        System.out.println("Poll sequence:");
        while (!deque4.isEmpty()) {
            System.out.print(deque4.poll() + " ");
        }
        System.out.println("\n");

        // 17
        System.out.println("17");
        Deque<String> deque5 = new ArrayDeque<>();
        String[] elements = {"a", "b", "c", "b", "a"};
        for (String el : elements) {
            deque5.add(el);
        }
        System.out.println("Original deque: " + deque5);
        deque5.removeFirstOccurrence("b");
        System.out.println("After removeFirstOccurrence('b'): " + deque5);
        deque5.removeLastOccurrence("a");
        System.out.println("After removeLastOccurrence('a'): " + deque5);
        System.out.println();

        // 18
        System.out.println("18");
        Deque<Integer> deque6 = new ArrayDeque<>();
        System.out.println("Initially: size=" + deque6.size() + ", isEmpty=" + deque6.isEmpty());
        deque6.add(100);
        System.out.println("After add: size=" + deque6.size() + ", isEmpty=" + deque6.isEmpty());
        deque6.add(200);
        System.out.println("After another add: size=" + deque6.size() + ", isEmpty=" + deque6.isEmpty());
        deque6.poll();
        System.out.println("After poll: size=" + deque6.size() + ", isEmpty=" + deque6.isEmpty());
        deque6.poll();
        System.out.println("After another poll: size=" + deque6.size() + ", isEmpty=" + deque6.isEmpty());
        System.out.println();

        // 19
        System.out.println("19");
        Deque<Integer> deque7 = new ArrayDeque<>();
        deque7.add(1);
        deque7.add(2);
        deque7.add(3);
        System.out.println("Before clear: " + deque7);
        deque7.clear();
        System.out.println("After clear peek(): " + deque7.peek());
        System.out.println("After clear isEmpty(): " + deque7.isEmpty());
        System.out.println();

        // 20
        System.out.println("20");
        String[] testStrings = {"Bob", "hello", "level", "A man a plan a canal Panama", "12345"};
        for (String str : testStrings) {
            System.out.println(str + " is palindrome: " + isPalindrome(str));
        }
    }
    public static boolean isValid(HashSet<String> allowedUsers, String username) {
        return allowedUsers.contains(username);
    }
    // Метод для проверки палиндрома
    public static boolean isPalindrome(String str) {
        str = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        Deque<Character> deque = new ArrayDeque<>();
        // Добавляем символы
        for (char c : str.toCharArray()) {
            deque.add(c);
        }
        // Проверяем палиндром
        while (deque.size() > 1) {
            if (!deque.pollFirst().equals(deque.pollLast())) {
                return false;
            }
        }
        return true;
    }
}