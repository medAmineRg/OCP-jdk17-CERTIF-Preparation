package me.medev.collections;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Demonstrates working with Arrays and Collections in Java
 */
public class CollectionsDemo {

    public static void demonstrateArrays() {
        System.out.println("=== Arrays Examples ===\n");

        // 1. Array Declaration and Initialization
        // One-dimensional array
        int[] numbers = new int[5]; // Default values (0)
        int[][] ok = new int[3][3]; // Another way to declare a 2D array
        String[] fruits = { "Apple", "Banana", "Orange" }; // Array literal

        // Multi-dimensional array
        int[][] matrix = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        // 2. Array Operations
        System.out.println("Array Operations:");

        // Filling array
        Arrays.fill(numbers, 42);
        System.out.println("Filled array: " + Arrays.toString(numbers));

        // Sorting
        int[] unsorted = { 5, 2, 8, 1, 9 };
        Arrays.sort(unsorted);
        System.out.println("Sorted array: " + Arrays.toString(unsorted));

        // Binary search (array must be sorted)
        int index = Arrays.binarySearch(unsorted, 8);
        System.out.println("Found 8 at index: " + index);

        // Copying arrays
        String[] fruitsCopy = Arrays.copyOf(fruits, fruits.length);
        System.out.println("Copied array: " + Arrays.toString(fruitsCopy));

        // Compare arrays
        System.out.println("Arrays equal: " + Arrays.equals(fruits, fruitsCopy));
    }

    public static void demonstrateList() {
        System.out.println("\n=== List Examples ===\n");

        // 1. ArrayList (dynamic array implementation)
        List<String> arrayList = new ArrayList<>();
        arrayList.add("First");
        arrayList.add("Second");
        arrayList.add("Third");
        System.out.println("ArrayList: " + arrayList);

        // Common List operations
        arrayList.add(1, "Inserted"); // Insert at index
        arrayList.set(0, "Updated First"); // Update element
        arrayList.remove("Second"); // Remove by object
        arrayList.remove(arrayList.size() - 1); // Remove by index

        System.out.println("Modified ArrayList: " + arrayList);
        System.out.println("Contains 'Inserted': " + arrayList.contains("Inserted"));

        // 2. LinkedList (doubly-linked list implementation)
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.addFirst(1); // Add at beginning
        linkedList.addLast(3); // Add at end
        linkedList.add(2); // Add to end
        System.out.println("\nLinkedList: " + linkedList);

        // LinkedList as Queue
        linkedList.offer(4); // Add to end
        System.out.println("First element: " + linkedList.peek());
        System.out.println("Removed first: " + linkedList.poll());

        // Sorting lists
        Collections.sort(linkedList);
        System.out.println("Sorted LinkedList: " + linkedList);
    }

    public static void demonstrateSet() {
        System.out.println("\n=== Set Examples ===\n");

        // 1. HashSet (unordered, allows null)
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Apple");
        hashSet.add("Banana");
        hashSet.add("Apple"); // Duplicate not added
        hashSet.add(null); // Allows null
        System.out.println("HashSet: " + hashSet);

        // 2. TreeSet (sorted, no null)
        Set<String> treeSet = new TreeSet<>();
        treeSet.add("Zoo");
        treeSet.add("Animal");
        treeSet.add("Bear");
        System.out.println("TreeSet (sorted): " + treeSet);

        // 3. LinkedHashSet (maintains insertion order)
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Third");
        linkedHashSet.add("First");
        linkedHashSet.add("Second");
        System.out.println("LinkedHashSet (insertion order): " + linkedHashSet);

        // Set operations
        Set<Integer> set1 = Set.of(1, 2, 3, 4);
        Set<Integer> set2 = Set.of(3, 4, 5, 6);

        // Union
        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        System.out.println("Union: " + union);

        // Intersection
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        System.out.println("Intersection: " + intersection);

        // Difference
        Set<Integer> difference = new HashSet<>(set1);
        difference.removeAll(set2);
        System.out.println("Difference: " + difference);
    }

    public static void demonstrateMap() {
        System.out.println("\n=== Map Examples ===\n");

        // 1. HashMap (unordered)
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("One", 1);
        hashMap.put("Two", 2);
        hashMap.put("Three", 3);
        System.out.println("HashMap: " + hashMap);

        // Common Map operations
        hashMap.putIfAbsent("Four", 4); // Add if key doesn't exist
        hashMap.replace("One", 11); // Replace value
        hashMap.remove("Two"); // Remove entry

        // Iterate over Map
        System.out.println("\nIterating HashMap:");
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            System.out.printf("Key: %s, Value: %d%n", entry.getKey(), entry.getValue());
        }

        // 2. TreeMap (sorted by keys)
        Map<String, Double> treeMap = new TreeMap<>();
        treeMap.put("C", 3.0);
        treeMap.put("A", 1.0);
        treeMap.put("B", 2.0);
        System.out.println("\nTreeMap (sorted by keys): " + treeMap);

        // 3. LinkedHashMap (maintains insertion order)
        Map<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Last", "3");
        linkedHashMap.put("First", "1");
        linkedHashMap.put("Middle", "2");
        System.out.println("LinkedHashMap (insertion order): " + linkedHashMap);
    }

    public static void demonstrateDeque() {
        System.out.println("\n=== Deque Examples ===\n");

        // ArrayDeque as a Stack (LIFO)
        Deque<String> stack = new ArrayDeque<>();
        stack.push("Bottom");
        stack.push("Middle");
        stack.push("Top");

        System.out.println("Stack: " + stack);
        System.out.println("Pop: " + stack.pop());
        System.out.println("After pop: " + stack);

        // ArrayDeque as a Queue (FIFO)
        Deque<Integer> queue = new ArrayDeque<>();
        queue.offer(1); // Add to tail
        queue.offer(2);
        queue.offer(3);

        System.out.println("\nQueue: " + queue);
        System.out.println("Poll: " + queue.poll()); // Remove from head
        System.out.println("After poll: " + queue);

        // ArrayDeque as a double-ended queue
        Deque<Character> deque = new ArrayDeque<>();
        deque.addFirst('A');
        deque.addLast('B');
        deque.addFirst('C');
        deque.addLast('D');

        System.out.println("\nDeque: " + deque);
        System.out.println("First element: " + deque.getFirst());
        System.out.println("Last element: " + deque.getLast());

        deque.removeFirst();
        deque.removeLast();
        System.out.println("After removing first and last: " + deque);
    }

    public static void demonstrateAll() {
        demonstrateArrays();
        demonstrateList();
        demonstrateSet();
        demonstrateMap();
        demonstrateDeque();
    }
}
