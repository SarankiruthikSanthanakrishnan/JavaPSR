// ================= ARRAYLIST =================

// add()      - Adds an element to the ArrayList.
//             Can insert at a specific index using add(index, value).

// get()      - Returns the element from the specified index.
//              Does not remove the element.

// set()      - Replaces the element at the specified index.
//             Returns the old element.

// remove()   - Removes an element using index or object.
//             Remaining elements shift to fill the gap.

// contains() - Checks whether the given element is present.
//             Returns true or false.

// indexOf()  - Returns the first occurrence index of an element.
//             Returns -1 if the element is not found.

// sort()     - Sorts the ArrayList in ascending order by default.
//             Can use Collections.reverseOrder() for descending order.

// ================= LINKEDLIST =================

// addFirst()  - Adds an element at the beginning of the LinkedList.
//              New element becomes the first node.

// addLast()   - Adds an element at the end of the LinkedList.
//              New element becomes the last node.

// getFirst()  - Returns the first element of the LinkedList.
//              Throws NoSuchElementException if the list is empty.

// getLast()   - Returns the last element of the LinkedList.
//              Throws NoSuchElementException if the list is empty.

// removeFirst() - Removes and returns the first element.
//                Throws NoSuchElementException if the list is empty.

// removeLast()  - Removes and returns the last element.
//                Throws NoSuchElementException if the list is empty.

// ================= QUEUE =================

// add()       - Inserts an element into the Queue.
//               Throws an exception if insertion is not possible.

// offer()     - Inserts an element into the Queue.
//               Returns false if insertion is not possible.

// peek()      - Returns the front element without removing it.
//               Returns null if the Queue is empty.

// element()   - Returns the front element without removing it.
//               Throws NoSuchElementException if the Queue is empty.

// poll()      - Retrieves and removes the front element.
//               Returns null if the Queue is empty.

// remove()    - Retrieves and removes the front element.
//               Throws NoSuchElementException if the Queue is empty.

// ================= DEQUE =================

// addFirst()  - Inserts an element at the front of the Deque.
//               Throws an exception if insertion is not possible.

// addLast()   - Inserts an element at the end of the Deque.
//               Throws an exception if insertion is not possible.

// offerFirst() - Inserts an element at the front of the Deque.
//                Returns false if insertion is not possible.

// offerLast()  - Inserts an element at the end of the Deque.
//                Returns false if insertion is not possible.

// pollFirst()  - Removes and returns the first element.
//                Returns null if the Deque is empty.

// pollLast()   - Removes and returns the last element.
//                Returns null if the Deque is empty.

// ================= PRIORITY QUEUE =================

// offer()     - Inserts an element into the PriorityQueue.
//               Element is arranged based on priority.

// add()       - Inserts an element into the PriorityQueue.
//               Throws an exception if insertion is not possible.

// peek()      - Returns the highest-priority element without removing it.
//               Returns null if the PriorityQueue is empty.

// poll()      - Removes and returns the highest-priority element.
//               Returns null if the PriorityQueue is empty.

// remove()    - Removes the head (highest-priority) element.
//               Throws NoSuchElementException if the Queue is empty.

// contains()  - Checks whether the specified element is present.
//               Returns true or false.

// ================= SET =================

// add()       - Adds a new element to the Set.
//               Duplicate elements are not allowed.

// remove()    - Removes the specified element from the Set.
//               Returns true if the element was present.

// contains()  - Checks whether the specified element exists.
//               Returns true or false.

// size()      - Returns the number of elements in the Set.
//               Duplicate elements are counted only once.

// clear()     - Removes all elements from the Set.
//               Makes the Set empty.

// ================= HASHSET =================

// add()       - Adds an element to the HashSet.
//               Duplicate elements are ignored.

// remove()    - Removes the specified element from the HashSet.
//               Returns true if the element was present.

// contains()  - Checks whether an element exists in the HashSet.
//               Returns true or false.

// iterator()  - Creates an Iterator to traverse the HashSet.
//               Uses hasNext() and next() to access elements.

// ================= TREESET =================

// first()     - Returns the smallest element in the TreeSet.
//               Throws NoSuchElementException if the set is empty.

// last()      - Returns the largest element in the TreeSet.
//               Throws NoSuchElementException if the set is empty.

// lower()     - Returns the greatest element strictly smaller than the given value.
//               Returns null if no such element exists.

// higher()    - Returns the smallest element strictly greater than the given value.
//               Returns null if no such element exists.

// floor()     - Returns the greatest element smaller than or equal to the given value.
//               Returns null if no such element exists.

// ceiling()   - Returns the smallest element greater than or equal to the given value.
//               Returns null if no such element exists.

// ================= MAP =================

// put()           - Adds a key-value pair into the Map.
//                   If the key already exists, its value is replaced.

// get()           - Returns the value associated with the specified key.
//                   Returns null if the key is not found.

// remove()        - Removes the specified key and its associated value.
//                   Returns the removed value.

// containsKey()   - Checks whether the specified key exists.
//                   Returns true or false.

// containsValue() - Checks whether the specified value exists.
//                   Returns true or false.

// keySet()        - Returns all keys as a Set.
//                   Useful for traversing keys.

// values()        - Returns all values as a Collection.
//                   Useful for traversing values.

// ================= HASHMAP =================

// put()          - Inserts a key-value pair into the HashMap.
//                  Replaces the old value if the key already exists.

// get()          - Returns the value associated with the given key.
//                  Returns null if the key is not found.

// putIfAbsent()  - Inserts the key-value pair only if the key is absent.
//                  Does not replace an existing non-null value.

// replace()      - Replaces the value associated with an existing key.
//                  Does nothing if the key is not present.

// getOrDefault() - Returns the value associated with the given key.
//                  Returns the specified default value if the key is absent.

// entrySet()     - Returns all key-value pairs as a Set of Map.Entry.
//                  Use getKey() and getValue() to access each entry.

// ================= STACK =================

// push()        - Adds an element to the top of the Stack.
//                 Follows the LIFO (Last In First Out) principle.

// pop()         - Removes and returns the top element from the Stack.
//                 Throws EmptyStackException if the Stack is empty.

// peek()        - Returns the top element without removing it.
//                 Throws EmptyStackException if the Stack is empty.

// search()      - Searches for an element in the Stack.
//                 Returns its 1-based position from the top, or -1 if not found.

// empty()       - Checks whether the Stack contains any elements.
//                 Returns true if empty, otherwise false.
package Day13;

import java.util.*;
import java.util.Collections;

public class Collection {

    public static void main(String[] args) {

        // =====================================
        // 1. ARRAYLIST
        // =====================================

        System.out.println("\n===== ARRAYLIST =====");

        ArrayList<Integer> list = new ArrayList<>();

        // Adding elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(1, 15);

        System.out.println("ArrayList: " + list);

        // Accessing elements
        System.out.println("Get: " + list.get(0));
        System.out.println("First: " + list.getFirst());
        System.out.println("Last: " + list.getLast());

        // Updating
        list.set(0, 100);
        System.out.println("After set: " + list);

        // Searching
        System.out.println("Contains 20: " + list.contains(20));
        System.out.println("Index of 30: " + list.indexOf(30));
        System.out.println("Last index of 30: " + list.lastIndexOf(30));

        // Traversal
        for (int n : list) {
            System.out.print(n + " ");
        }
        System.out.println();

        // Sorting
        Collections.sort(list);
        System.out.println("Ascending: " + list);

        Collections.reverse(list);
        System.out.println("Descending: " + list);

        // Removing
        list.remove(Integer.valueOf(20));
        list.remove(0);
        System.out.println("After remove: " + list);

        System.out.println("Size: " + list.size());
        System.out.println("Is Empty: " + list.isEmpty());

        ArrayList<Integer> extra = new ArrayList<>();
        extra.add(50);
        extra.add(60);

        list.addAll(extra);
        System.out.println("After addAll: " + list);

        list.clear();
        System.out.println("After clear: " + list);

        // =====================================
        // 2. LINKEDLIST
        // =====================================

        System.out.println("\n===== LINKEDLIST =====");

        LinkedList<Integer> linkedList = new LinkedList<>();

        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);

        // Adding elements
        linkedList.addFirst(5);
        linkedList.addLast(40);

        System.out.println("LinkedList: " + linkedList);

        // Accessing
        System.out.println("First: " + linkedList.getFirst());
        System.out.println("Last: " + linkedList.getLast());
        System.out.println("Get index 2: " + linkedList.get(2));
        System.out.println("Peek: " + linkedList.peek());

        // Updating
        linkedList.set(1, 100);
        System.out.println("After set: " + linkedList);

        // Searching
        System.out.println("Contains 30: " + linkedList.contains(30));
        System.out.println("Index: " + linkedList.indexOf(30));

        // Removing
        linkedList.removeFirst();
        linkedList.removeLast();
        linkedList.remove(Integer.valueOf(100));

        System.out.println("After remove: " + linkedList);

        // Traversal
        for (int n : linkedList) {
            System.out.print(n + " ");
        }
        System.out.println();

        System.out.println("Size: " + linkedList.size());

        linkedList.clear();

        // =====================================
        // 3. QUEUE
        // =====================================

        System.out.println("\n===== QUEUE =====");

        Queue<Integer> queue = new LinkedList<>();

        // Adding
        queue.add(10);
        queue.add(20);
        queue.offer(30);
        queue.offer(40);

        System.out.println("Queue: " + queue);

        // Accessing
        System.out.println("Peek: " + queue.peek());
        System.out.println("Element: " + queue.element());

        // Removing
        System.out.println("Poll: " + queue.poll());
        System.out.println("Remove: " + queue.remove());

        // Searching
        System.out.println("Contains 40: " + queue.contains(40));

        // Traversal
        for (int n : queue) {
            System.out.print(n + " ");
        }
        System.out.println();

        System.out.println("Size: " + queue.size());
        System.out.println("Is Empty: " + queue.isEmpty());

        queue.clear();

        // =====================================
        // 4. DEQUE
        // =====================================

        System.out.println("\n===== DEQUE =====");

        Deque<Integer> deque = new ArrayDeque<>();

        // Adding at both ends
        deque.addFirst(20);
        deque.addLast(30);

        deque.offerFirst(10);
        deque.offerLast(40);

        System.out.println("Deque: " + deque);

        // Accessing
        System.out.println("First: " + deque.getFirst());
        System.out.println("Last: " + deque.getLast());
        System.out.println("Peek First: " + deque.peekFirst());
        System.out.println("Peek Last: " + deque.peekLast());

        // Removing at both ends
        System.out.println("Remove First: " + deque.removeFirst());
        System.out.println("Remove Last: " + deque.removeLast());

        // Stack-style operations
        deque.push(5);
        System.out.println("After push: " + deque);
        System.out.println("Pop: " + deque.pop());

        // Searching
        System.out.println("Contains 20: " + deque.contains(20));

        System.out.println("Size: " + deque.size());

        deque.clear();

        // =====================================
        // 5. PRIORITY QUEUE - MIN HEAP
        // =====================================

        System.out.println("\n===== MIN HEAP =====");

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        minHeap.add(40);
        minHeap.add(10);
        minHeap.add(30);
        minHeap.offer(20);

        System.out.println("Min Heap: " + minHeap);

        // Smallest element
        System.out.println("Peek: " + minHeap.peek());

        // Searching
        System.out.println("Contains 30: " + minHeap.contains(30));

        // Removing smallest element
        System.out.println("Poll: " + minHeap.poll());
        System.out.println("Remove: " + minHeap.remove());

        System.out.println("Size: " + minHeap.size());

        // Traversal order is not guaranteed to be sorted
        System.out.println("Remaining Heap: " + minHeap);

        // Get elements in priority order
        while (!minHeap.isEmpty()) {
            System.out.print(minHeap.poll() + " ");
        }
        System.out.println();

        // =====================================
        // 6. PRIORITY QUEUE - MAX HEAP
        // =====================================

        System.out.println("\n===== MAX HEAP =====");

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        maxHeap.add(40);
        maxHeap.add(10);
        maxHeap.add(30);
        maxHeap.offer(20);

        System.out.println("Max Heap: " + maxHeap);
        System.out.println("Maximum: " + maxHeap.peek());

        while (!maxHeap.isEmpty()) {
            System.out.print(maxHeap.poll() + " ");
        }
        System.out.println();

        // =====================================
        // 7. SET INTERFACE
        // =====================================

        System.out.println("\n===== SET =====");

        Set<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10); // Duplicate ignored

        System.out.println("Set: " + set);

        System.out.println("Contains 20: " + set.contains(20));

        set.remove(20);

        System.out.println("After remove: " + set);
        System.out.println("Size: " + set.size());
        System.out.println("Is Empty: " + set.isEmpty());

        for (int n : set) {
            System.out.print(n + " ");
        }
        System.out.println();

        set.clear();

        // =====================================
        // 8. HASHSET
        // =====================================

        System.out.println("\n===== HASHSET =====");

        HashSet<String> hashSet = new HashSet<>();

        hashSet.add("Java");
        hashSet.add("Python");
        hashSet.add("C++");
        hashSet.add("Java");

        System.out.println("HashSet: " + hashSet);

        System.out.println("Contains Java: " + hashSet.contains("Java"));

        hashSet.remove("Python");

        System.out.println("After remove: " + hashSet);

        System.out.println("Size: " + hashSet.size());

        for (String s : hashSet) {
            System.out.println(s);
        }

        hashSet.clear();

        // =====================================
        // 9. TREESET
        // =====================================

        System.out.println("\n===== TREESET =====");

        TreeSet<Integer> treeSet = new TreeSet<>();

        treeSet.add(50);
        treeSet.add(10);
        treeSet.add(40);
        treeSet.add(20);
        treeSet.add(30);
        treeSet.add(10);

        System.out.println("TreeSet: " + treeSet);

        // First and last
        System.out.println("First: " + treeSet.first());
        System.out.println("Last: " + treeSet.last());

        // Searching
        System.out.println("Contains 30: " + treeSet.contains(30));

        // Nearest element operations
        System.out.println("Lower than 30: " + treeSet.lower(30));
        System.out.println("Higher than 30: " + treeSet.higher(30));
        System.out.println("Floor of 30: " + treeSet.floor(30));
        System.out.println("Ceiling of 30: " + treeSet.ceiling(30));

        // Removing
        treeSet.remove(20);
        System.out.println("After remove: " + treeSet);

        System.out.println("Descending: " + treeSet.descendingSet());

        System.out.println("Poll First: " + treeSet.pollFirst());
        System.out.println("Poll Last: " + treeSet.pollLast());

        System.out.println("Size: " + treeSet.size());

        treeSet.clear();

        // =====================================
        // 10. MAP INTERFACE
        // =====================================

        System.out.println("\n===== MAP =====");

        Map<Integer, String> map = new HashMap<>();

        // Adding key-value pairs
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        System.out.println("Map: " + map);

        // Accessing
        System.out.println("Get: " + map.get(1));
        System.out.println("Get Or Default: " +
                map.getOrDefault(4, "Not Found"));

        // Updating
        map.put(1, "Java Programming");
        map.replace(2, "Python Programming");
        map.putIfAbsent(4, "JavaScript");

        System.out.println("After update: " + map);

        // Searching
        System.out.println("Contains Key 1: " + map.containsKey(1));
        System.out.println("Contains Value C++: " +
                map.containsValue("C++"));

        // Traversal - Keys
        System.out.println("Keys: " + map.keySet());

        // Traversal - Values
        System.out.println("Values: " + map.values());

        // Traversal - Entries
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(
                    entry.getKey() + " = " + entry.getValue());
        }

        // Removing
        map.remove(3);

        System.out.println("After remove: " + map);
        System.out.println("Size: " + map.size());

        map.clear();

        // =====================================
        // 11. HASHMAP
        // =====================================

        System.out.println("\n===== HASHMAP =====");

        HashMap<Integer, String> hashMap = new HashMap<>();

        hashMap.put(101, "Saran");
        hashMap.put(102, "Arun");
        hashMap.put(103, "Kumar");

        // Duplicate key updates existing value
        hashMap.put(101, "Saran K");

        System.out.println("HashMap: " + hashMap);

        System.out.println("Get: " + hashMap.get(101));

        System.out.println("Contains Key: " +
                hashMap.containsKey(102));

        System.out.println("Contains Value: " +
                hashMap.containsValue("Arun"));

        hashMap.replace(102, "Arun Kumar");

        // Traversal
        hashMap.forEach((key, value) -> System.out.println(key + " : " + value));

        hashMap.remove(103);

        System.out.println("After remove: " + hashMap);
        System.out.println("Size: " + hashMap.size());

        hashMap.clear();

        // =====================================
        // 12. STACK
        // =====================================

        System.out.println("\n===== STACK =====");

        Stack<Integer> stack = new Stack<>();

        // Adding elements
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("Stack: " + stack);

        // Accessing top element
        System.out.println("Peek: " + stack.peek());

        // Removing top element
        System.out.println("Pop: " + stack.pop());

        System.out.println("After Pop: " + stack);

        // Searching
        System.out.println("Search 20: " + stack.search(20));
        System.out.println("Search 100: " + stack.search(100));

        // Traversal
        for (int n : stack) {
            System.out.print(n + " ");
        }
        System.out.println();

        System.out.println("Size: " + stack.size());
        System.out.println("Empty: " + stack.empty());

        stack.clear();

        System.out.println("After clear: " + stack);

        // =====================================
        // END
        // =====================================

        System.out.println("\n===== ALL COLLECTIONS COMPLETED =====");
    }
}
