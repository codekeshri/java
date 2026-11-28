package com.arvind.basics.collections;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;

/**
 * One-stop reference for the Java Collections Framework.
 * Every popular implementation, grouped by the interface it belongs to,
 * with the Big-O characteristics that actually matter for interviews
 * called out inline.
 *
 * Hierarchy (top-level):
 *   Collection
 *     ├── List   : ArrayList, LinkedList, Vector, Stack
 *     ├── Set    : HashSet, LinkedHashSet, TreeSet
 *     └── Queue  : LinkedList, PriorityQueue, ArrayDeque (also a Deque)
 *   Map (not a Collection): HashMap, LinkedHashMap, TreeMap
 */
public class CollectionsFramework {

    public static void main(String[] args) {
        listDemo();
        stackDemo();
        queueDemo();
        dequeDemo();
        priorityQueueDemo();
        setDemo();
        mapDemo();
        sortingAndComparatorDemo();
        cpToolkitDemo();
    }

    // ==========================================================
    // LIST — ordered, duplicates allowed, index-based access
    // ==========================================================
    private static void listDemo() {
        // ArrayList: backed by a resizable array. get/set O(1), add at end O(1) amortized,
        // add/remove in middle O(n) (shifts elements). Best default choice for random access.
        List<Integer> arrayList = new ArrayList<>();
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);
        arrayList.add(9);
        System.out.println("ArrayList: " + arrayList);
        System.out.println("size=" + arrayList.size() + " contains(12)=" + arrayList.contains(12));
        System.out.println("remove(index 1)=" + arrayList.remove(1) + " -> " + arrayList);
        System.out.println("reversed()=" + arrayList.reversed()); // Java 21+
        System.out.println("indexOf(9)=" + arrayList.indexOf(9));

        List<Integer> other = new ArrayList<>(List.of(9, 19, 29));
        System.out.println("addAll=" + arrayList.addAll(other) + " -> " + arrayList);
        System.out.println("removeAll=" + arrayList.removeAll(other) + " -> " + arrayList);

        // LinkedList: doubly-linked list. add/remove at head/tail O(1), get(index) O(n)
        // since it must walk the list. Also implements Deque and Queue (see below).
        List<String> linkedList = new LinkedList<>();
        linkedList.add("Kiwi");
        linkedList.add("Papaya");
        linkedList.add("Mango");
        linkedList.add(0, "Apple"); // O(1) here because it's a head insert
        System.out.println("LinkedList: " + linkedList);

        // Vector: legacy, synchronized (thread-safe) version of ArrayList.
        // Rarely used today — CopyOnWriteArrayList/Collections.synchronizedList
        // are the modern equivalents when thread safety is actually needed.
        List<String> vector = new Vector<>();
        vector.add("Delhi");
        vector.add("Mumbai");
        System.out.println("Vector (legacy, synchronized): " + vector);

        // Iteration
        List<String> fruits = new ArrayList<>(List.of("Kiwi", "Papaya", "Mango", "Apple", "Watermelon", "Guava"));
        Iterator<String> it = fruits.listIterator();
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) sb.append(it.next()).append(" ");
        System.out.println("Iterated fruits: " + sb.toString().trim());

        // subList is a VIEW backed by the original list — mutating it mutates fruits too
        List<String> smallList = fruits.subList(1, 3);
        System.out.println("subList(1,3): " + smallList);
    }

    // ==========================================================
    // STACK — LIFO
    // ==========================================================
    private static void stackDemo() {

        // java.util.Stack extends Vector -> synchronized, legacy.
        // Prefer ArrayDeque as a stack in new code (see dequeDemo below): faster, unsynchronized.
        Stack<String> st = new Stack<>();
        st.push("Munger");
        st.push("Delhi");
        st.push("Mumbai");
        st.push("Valsad");
        st.push("Bangalore");
        st.push("Dubai");
        st.push("London");
        st.pop();
        System.out.println("isEmpty=" + st.isEmpty() + " peek=" + st.peek());
        System.out.println(st);
    }

    // ==========================================================
    // QUEUE — FIFO
    // ==========================================================
    private static void queueDemo() {

        Queue<Integer> q = new LinkedList<>();
        q.offer(10);
        q.offer(20);
        q.offer(30);
        q.offer(40);
        q.offer(50);
        System.out.println(q);
        q.poll(); // removes head, returns null if empty (vs remove() which throws)
        System.out.println(q);
        System.out.println("poll()=" + q.poll());
        System.out.println(q);
        System.out.println("peek()=" + q.peek());
        while (!q.isEmpty()) System.out.println("drain: " + q.poll());
        System.out.println("poll on empty=" + q.poll());   // null, no exception
        System.out.println("peek on empty=" + q.peek());   // null, no exception
    }

    // ==========================================================
    // DEQUE — double-ended queue, also the modern Stack replacement
    // ==========================================================
    private static void dequeDemo() {

        // ArrayDeque: resizable array based, no capacity limit, NOT synchronized.
        // Use it as a Queue, a Stack, or a plain double-ended structure — it's
        // faster than LinkedList for stack/queue use and faster than Stack/Vector.
        Deque<Integer> dq = new ArrayDeque<>();
        dq.add(2);
        dq.offer(10);
        dq.offerLast(20);
        dq.offerFirst(200);
        System.out.println(dq); // [200, 2, 10, 20]
        System.out.println("poll()=" + dq.poll());
        System.out.println(dq);
        System.out.println("pollLast()=" + dq.pollLast());
        System.out.println(dq);
        dq.pollFirst();
        dq.add(400);
        System.out.println(dq);
        System.out.println("peek=" + dq.peek() + " peekFirst=" + dq.peekFirst() + " peekLast=" + dq.peekLast());

        // Using ArrayDeque as a stack (preferred over java.util.Stack):
        Deque<String> stack = new ArrayDeque<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("ArrayDeque-as-stack pop=" + stack.pop() + " -> " + stack);
    }

    // ==========================================================
    // PRIORITY QUEUE — heap-backed, elements ordered by priority
    // ==========================================================
    private static void priorityQueueDemo() {

        // Min-heap by default: poll() always returns the smallest element.
        // add/offer O(log n), peek O(1). Iteration order is NOT sorted order.
        Queue<Integer> minHeap = new PriorityQueue<>();
        minHeap.addAll(List.of(5, 1, 9, 3, 7));
        System.out.println("min-heap peek=" + minHeap.peek());
        StringBuilder order = new StringBuilder();
        while (!minHeap.isEmpty()) order.append(minHeap.poll()).append(" ");
        System.out.println("poll order (ascending): " + order.toString().trim());

        // Max-heap via a reverse comparator
        Queue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeap.addAll(List.of(5, 1, 9, 3, 7));
        order.setLength(0);
        while (!maxHeap.isEmpty()) order.append(maxHeap.poll()).append(" ");
        System.out.println("poll order (descending): " + order.toString().trim());
    }

    // ==========================================================
    // SET — no duplicates
    // ==========================================================
    private static void setDemo() {

        // HashSet: O(1) add/contains/remove, no ordering guarantee at all.
        Set<Integer> hashSet = new HashSet<>();
        hashSet.add(30);
        hashSet.add(10);
        hashSet.add(20);
        hashSet.add(10); // duplicate, ignored
        System.out.println("HashSet (unordered): " + hashSet);

        // LinkedHashSet: O(1) like HashSet, but preserves insertion order.
        Set<Integer> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add(30);
        linkedHashSet.add(10);
        linkedHashSet.add(20);
        System.out.println("LinkedHashSet (insertion order): " + linkedHashSet);

        // TreeSet: O(log n) operations, always kept in sorted order (via
        // Comparable or a supplied Comparator). Backed by a Red-Black tree.
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(30);
        treeSet.add(10);
        treeSet.add(20);
        System.out.println("TreeSet (sorted): " + treeSet);
        System.out.println("first=" + ((TreeSet<Integer>) treeSet).first()
                + " last=" + ((TreeSet<Integer>) treeSet).last());
    }

    // ==========================================================
    // MAP — key/value pairs, unique keys
    // ==========================================================
    private static void mapDemo() {

        // HashMap: O(1) get/put average case, no ordering guarantee.
        Map<String, String> map = new HashMap<>();
        map.put("arvind", "keshri");
        map.put("anuj", "sharma");
        map.put("apna", "college");
        map.put("agli", "baar");
        map.remove("apna");
        map.put("arvind", "kumar"); // overwrites existing value for key "arvind"
        System.out.println("HashMap: " + map);
        System.out.println("get(arvind)=" + map.get("arvind"));
        System.out.println("containsKey(shashi)=" + map.containsKey("shashi"));

        Collection<String> values = map.values();
        System.out.println("values(): " + values);

        Set<Map.Entry<String, String>> entries = map.entrySet();
        for (Map.Entry<String, String> entry : entries) {
            System.out.println(entry + " key=" + entry.getKey() + " value=" + entry.getValue());
        }

        // LinkedHashMap: HashMap + preserves insertion order (or access order,
        // if constructed with accessOrder=true — handy for building an LRU cache).
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("c", 3);
        linkedHashMap.put("a", 1);
        linkedHashMap.put("b", 2);
        System.out.println("LinkedHashMap (insertion order): " + linkedHashMap);

        // TreeMap: O(log n) operations, keys always kept sorted.
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("c", 3);
        treeMap.put("a", 1);
        treeMap.put("b", 2);
        System.out.println("TreeMap (sorted by key): " + treeMap);
        System.out.println("firstKey=" + ((TreeMap<String, Integer>) treeMap).firstKey()
                + " lastKey=" + ((TreeMap<String, Integer>) treeMap).lastKey());
    }

    // ==========================================================
    // SORTING & COMPARATORS
    // ==========================================================
    private static void sortingAndComparatorDemo() {

        List<Integer> list = new ArrayList<>(List.of(5, 2, 9, 1, 7));

        Collections.sort(list); // natural order, needs Comparable
        System.out.println("natural sort: " + list);

        // Explicit lambda Comparator
        Collections.sort(list, (Integer a, Integer b) -> a - b);
        Collections.sort(list, (a, b) -> a - b);              // ascending, inferred types
        Collections.sort(list, (a, b) -> b - a);              // descending
        Collections.sort(list, (a, b) -> Integer.compare(a, b)); // ascending, overflow-safe
        Collections.sort(list, (a, b) -> Integer.compare(b, a)); // descending, overflow-safe
        Collections.sort(list);                                // back to natural order
        System.out.println("after Integer.compare(b,a) then re-sort: " + list);

        Collections.sort(list, Comparator.reverseOrder());
        System.out.println("Comparator.reverseOrder(): " + list);

        Collections.sort(list, Comparator.naturalOrder());
        System.out.println("Comparator.naturalOrder(): " + list);
    }

    // ==========================================================
    // CP TOOLKIT — what C++'s <algorithm>/<set> gives you for free,
    // and Java's equivalents (built-in or hand-rolled).
    // ==========================================================
    private static void cpToolkitDemo() {

        int[] arr = {1, 3, 3, 3, 5, 7, 9, 9, 11};
        System.out.println("array: " + Arrays.toString(arr));

        // ---- 1. Arrays.binarySearch — like std::binary_search but returns an index ----
        // Requires the array to already be sorted. If found, returns *some* index
        // with that value (not guaranteed first/last if duplicates exist).
        // If NOT found, returns (-(insertion point) - 1)  — a common gotcha.
        int idx = Arrays.binarySearch(arr, 3);
        System.out.println("Arrays.binarySearch(3) -> some matching index = " + idx);
        int notFound = Arrays.binarySearch(arr, 4);
        System.out.println("Arrays.binarySearch(4) -> " + notFound
                + "  (insertion point = " + (-(notFound) - 1) + ")");

        // ---- 2. lower_bound equivalent: first index with arr[i] >= target ----
        System.out.println("lowerBound(3) = " + lowerBound(arr, 3) + "  (C++: lower_bound)");
        System.out.println("lowerBound(4) = " + lowerBound(arr, 4));

        // ---- 3. upper_bound equivalent: first index with arr[i] > target ----
        System.out.println("upperBound(3) = " + upperBound(arr, 3) + "  (C++: upper_bound)");
        System.out.println("count of 3s = " + (upperBound(arr, 3) - lowerBound(arr, 3))
                + "  (upper_bound - lower_bound trick)");

        // ---- 4. TreeSet/TreeMap as a sorted container with log(n) neighbor queries ----
        // This is Java's real answer to std::set's lower_bound/upper_bound member functions —
        // don't hand-roll binary search when your data structure IS a TreeSet/TreeMap.
        NavigableSet<Integer> sortedSet = new TreeSet<>(List.of(1, 3, 5, 7, 9, 11));
        System.out.println("TreeSet: " + sortedSet);
        System.out.println("ceiling(4) [C++ lower_bound]  = " + sortedSet.ceiling(4));  // first >= 4
        System.out.println("higher(5)  [C++ upper_bound]  = " + sortedSet.higher(5));   // first > 5
        System.out.println("floor(4)                      = " + sortedSet.floor(4));   // last <= 4
        System.out.println("lower(5)                      = " + sortedSet.lower(5));   // last < 5

        NavigableMap<Integer, String> sortedMap = new TreeMap<>();
        sortedMap.put(1, "a");
        sortedMap.put(5, "b");
        sortedMap.put(9, "c");
        System.out.println("TreeMap ceilingKey(3) = " + sortedMap.ceilingKey(3));
        System.out.println("TreeMap floorEntry(6) = " + sortedMap.floorEntry(6));

        // ---- 5. Sorting gotchas Java devs coming from C++ hit ----
        // int[] / Integer[] sort DIFFERENTLY:
        int[] prims = {5, 2, 9, 1};
        Arrays.sort(prims); // primitives -> dual-pivot quicksort, NOT stable, no custom comparator allowed
        System.out.println("Arrays.sort(int[]): " + Arrays.toString(prims));

        Integer[] boxed = {5, 2, 9, 1};
        Arrays.sort(boxed, Collections.reverseOrder()); // Object[] -> TimSort, stable, comparator allowed
        System.out.println("Arrays.sort(Integer[], comparator): " + Arrays.toString(boxed));
        // Takeaway: if you need a custom comparator (e.g. sort pairs by second element),
        // you MUST use the boxed type (Integer[], int[][] rows are fine since rows are objects).

        int[][] pairs = {{3, 1}, {1, 5}, {2, 2}};
        Arrays.sort(pairs, (a, b) -> a[1] - b[1]); // sort by 2nd column — works, rows are Object refs
        System.out.println("2D array sorted by col 1: " + Arrays.deepToString(pairs));

        // ---- 6. Fast I/O — Scanner is too slow for CP-scale input; use BufferedReader ----
        // (Not executed here since there's no stdin in this demo — shown as reference.)
        System.out.println("Fast I/O pattern: see readFastInput() below for a ready-to-paste template.");
    }

    /** First index i such that arr[i] >= target (C++ std::lower_bound). arr must be sorted. */
    private static int lowerBound(int[] arr, int target) {
        int lo = 0, hi = arr.length; // hi is exclusive
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] < target) lo = mid + 1;
            else hi = mid;
        }
        return lo; // == arr.length if target is greater than everything
    }

    /** First index i such that arr[i] > target (C++ std::upper_bound). arr must be sorted. */
    private static int upperBound(int[] arr, int target) {
        int lo = 0, hi = arr.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] <= target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    /**
     * Ready-to-paste fast input template for CP — Scanner is notoriously slow
     * (buffered char-by-char parsing) and costs people TLE on large inputs.
     * BufferedReader + StringTokenizer is the standard Java CP substitute for
     * C++'s cin with sync_with_stdio(false).
     */
    @SuppressWarnings("unused")
    private static void readFastInput() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = Integer.parseInt(st.nextToken());
        br.close();
    }
}