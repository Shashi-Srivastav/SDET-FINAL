

/*
 * DSA topics in simple Java - one small program per topic, in learning order.
 * Run:  javac DSATopics.java  then  java DSATopics
 * Tip: comment out steps in main() and study one step at a time.
 */
public class DSATopics {

    static void title(String t) {
        System.out.println("\n==================== " + t + " ====================");
    }

    static void print(int[] a) {
        System.out.println(Arrays.toString(a));
    }

    public static void main(String[] args) {
        step1Foundations();
        step2ArrayTechniques();
        step3SimpleSorting();
        step4Searching();
        step5AdvancedSorting();
        step6LinkedList();
        step7StackAndQueue();
        step8Hashing();
        step9Trees();
        step10Graphs();
        step11Backtracking();
        step12DynamicProgramming();
        step13Extras();
    }

    // =====================================================================
    // STEP 1: FOUNDATIONS
    // =====================================================================
    static void step1Foundations() {
        title("STEP 1: FOUNDATIONS");

        // Arrays and loops
        int[] arr = { 5, 3, 8, 1 };
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // Strings and StringBuilder (String is immutable, StringBuilder is mutable)
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println("Append : " + sb);
        System.out.println("Reverse: " + sb.reverse());

        // Input: Scanner sc = new Scanner(System.in); int x = sc.nextInt();
        // (not used here so the program doesn't wait for input)

        // ---- Big O examples ----
        // O(1): one step, no matter the size
        System.out.println("O(1)     first element = " + arr[0]);

        // O(n): one loop
        int total = 0;
        for (int v : arr) {
            total += v;
        }
        System.out.println("O(n)     sum = " + total);

        // O(n^2): loop inside loop
        int pairs = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                pairs++;
            }
        }
        System.out.println("O(n^2)   pairs visited = " + pairs);

        // O(log n): the problem halves every step
        int n = 16, steps = 0;
        while (n > 1) {
            n = n / 2;
            steps++;
        }
        System.out.println("O(log n) halving 16 takes " + steps + " steps");

        // ---- Recursion basics ----
        System.out.println("factorial(5)   = " + factorial(5));
        System.out.println("fibonacci(7)   = " + fib(7));
        System.out.println("sumDigits(1234)= " + sumDigits(1234));
    }

    static int factorial(int n) {
        if (n <= 1)
            return 1; // base case
        return n * factorial(n - 1); // recursive case
    }

    static int fib(int n) {
        if (n <= 1)
            return n;
        return fib(n - 1) + fib(n - 2);
    }

    static int sumDigits(int n) {
        if (n == 0)
            return 0;
        return (n % 10) + sumDigits(n / 10);
    }

    // =====================================================================
    // STEP 2: ARRAY & STRING TECHNIQUES
    // =====================================================================
    static void step2ArrayTechniques() {
        title("STEP 2: ARRAY & STRING TECHNIQUES");
        int[] arr = { 2, 4, 6, 8, 10, 12 };

        // Linear Search
        System.out.println("Linear search 8 -> index " + linearSearch(arr, 8));

        // Prefix Sum: sum of any range in O(1) after O(n) setup
        int[] prefix = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }
        int l = 1, r = 3; // sum of arr[1..3] = 4 + 6 + 8
        System.out.println("Prefix sum of range [1..3] = " + (prefix[r + 1] - prefix[l]));

        // Two Pointer: find a pair with a given sum in a SORTED array
        int target = 14;
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                System.out.println("Two pointer pair for " + target + ": " + arr[left] + " + " + arr[right]);
                break;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        // Sliding Window: max sum of any subarray of size k
        int[] nums = { 1, 4, 2, 10, 2, 3, 1, 0, 20 };
        int k = 3;
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }
        int maxSum = windowSum;
        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i] - nums[i - k]; // add new element, remove old one
            maxSum = Math.max(maxSum, windowSum);
        }
        System.out.println("Sliding window max sum (k=3) = " + maxSum);

        // Kadane's Algorithm: maximum subarray sum
        int[] kad = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        int current = kad[0], best = kad[0];
        for (int i = 1; i < kad.length; i++) {
            current = Math.max(kad[i], current + kad[i]);
            best = Math.max(best, current);
        }
        System.out.println("Kadane max subarray sum = " + best);

        // Moore's Voting Algorithm: majority element (appears more than n/2 times)
        int[] vote = { 2, 2, 1, 1, 2, 2, 3, 2 };
        int candidate = 0, count = 0;
        for (int v : vote) {
            if (count == 0)
                candidate = v;
            count += (v == candidate) ? 1 : -1;
        }
        System.out.println("Majority element = " + candidate);
    }

    static int linearSearch(int[] a, int key) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == key)
                return i;
        }
        return -1;
    }

    // =====================================================================
    // STEP 3: SIMPLE SORTING
    // =====================================================================
    static void step3SimpleSorting() {
        title("STEP 3: SIMPLE SORTING");
        int[] data = { 64, 25, 12, 22, 11 };

        int[] a = Arrays.copyOf(data, data.length);
        bubbleSort(a);
        System.out.print("Bubble sort   : ");
        print(a);

        a = Arrays.copyOf(data, data.length);
        selectionSort(a);
        System.out.print("Selection sort: ");
        print(a);

        a = Arrays.copyOf(data, data.length);
        insertionSort(a);
        System.out.print("Insertion sort: ");
        print(a);
    }

    // Repeatedly swap neighbours if they are in the wrong order. O(n^2)
    static void bubbleSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped)
                break; // already sorted
        }
    }

    // Pick the smallest from the unsorted part and place it at the front. O(n^2)
    static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[min])
                    min = j;
            }
            int temp = a[i];
            a[i] = a[min];
            a[min] = temp;
        }
    }

    // Take each element and insert it in the correct place on its left. O(n^2)
    static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    // =====================================================================
    // STEP 4: SEARCHING (Binary Search - array must be sorted)
    // =====================================================================
    static void step4Searching() {
        title("STEP 4: BINARY SEARCH");
        int[] sorted = { 3, 8, 15, 23, 42, 56, 78 };
        System.out.println("Iterative: 23 found at index " + binarySearch(sorted, 23));
        System.out.println("Recursive: 56 found at index " + binarySearchRec(sorted, 56, 0, sorted.length - 1));
        System.out.println("Not found: 99 -> " + binarySearch(sorted, 99));
    }

    // O(log n)
    static int binarySearch(int[] a, int key) {
        int low = 0, high = a.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2; // avoids overflow
            if (a[mid] == key)
                return mid;
            else if (a[mid] < key)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    static int binarySearchRec(int[] a, int key, int low, int high) {
        if (low > high)
            return -1;
        int mid = low + (high - low) / 2;
        if (a[mid] == key)
            return mid;
        if (a[mid] < key)
            return binarySearchRec(a, key, mid + 1, high);
        return binarySearchRec(a, key, low, mid - 1);
    }

    // =====================================================================
    // STEP 5: ADVANCED SORTING
    // =====================================================================
    static void step5AdvancedSorting() {
        title("STEP 5: ADVANCED SORTING");
        int[] data = { 38, 27, 43, 3, 9, 82, 10 };

        int[] a = Arrays.copyOf(data, data.length);
        mergeSort(a, 0, a.length - 1);
        System.out.print("Merge sort   : ");
        print(a);

        a = Arrays.copyOf(data, data.length);
        quickSort(a, 0, a.length - 1);
        System.out.print("Quick sort   : ");
        print(a);

        a = Arrays.copyOf(data, data.length);
        countingSort(a);
        System.out.print("Counting sort: ");
        print(a);

        a = Arrays.copyOf(data, data.length);
        heapSort(a);
        System.out.print("Heap sort    : ");
        print(a);
    }

    // Merge Sort: divide into halves, sort each, merge. O(n log n), extra space
    // O(n)
    static void mergeSort(int[] a, int left, int right) {
        if (left >= right)
            return;
        int mid = left + (right - left) / 2;
        mergeSort(a, left, mid);
        mergeSort(a, mid + 1, right);
        merge(a, left, mid, right);
    }

    static void merge(int[] a, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            if (a[i] <= a[j])
                temp[k++] = a[i++];
            else
                temp[k++] = a[j++];
        }
        while (i <= mid)
            temp[k++] = a[i++];
        while (j <= right)
            temp[k++] = a[j++];
        for (int p = 0; p < temp.length; p++) {
            a[left + p] = temp[p];
        }
    }

    // Quick Sort: pick a pivot, put smaller on left and bigger on right. O(n log n)
    // average
    static void quickSort(int[] a, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(a, low, high);
            quickSort(a, low, pivotIndex - 1);
            quickSort(a, pivotIndex + 1, high);
        }
    }

    static int partition(int[] a, int low, int high) {
        int pivot = a[high]; // last element as pivot
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (a[j] < pivot) {
                i++;
                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        }
        int temp = a[i + 1];
        a[i + 1] = a[high];
        a[high] = temp;
        return i + 1;
    }

    // Counting Sort: works for small non-negative integers. O(n + max)
    static void countingSort(int[] a) {
        int max = a[0];
        for (int v : a)
            max = Math.max(max, v);
        int[] count = new int[max + 1];
        for (int v : a)
            count[v]++;
        int idx = 0;
        for (int value = 0; value <= max; value++) {
            while (count[value] > 0) {
                a[idx++] = value;
                count[value]--;
            }
        }
    }

    // Heap Sort: build a max heap, then repeatedly move the max to the end. O(n log
    // n)
    static void heapSort(int[] a) {
        int n = a.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(a, n, i);
        }
        for (int end = n - 1; end > 0; end--) {
            int temp = a[0];
            a[0] = a[end];
            a[end] = temp;
            heapify(a, end, 0);
        }
    }

    static void heapify(int[] a, int size, int i) {
        int largest = i, left = 2 * i + 1, right = 2 * i + 2;
        if (left < size && a[left] > a[largest])
            largest = left;
        if (right < size && a[right] > a[largest])
            largest = right;
        if (largest != i) {
            int temp = a[i];
            a[i] = a[largest];
            a[largest] = temp;
            heapify(a, size, largest);
        }
    }

    // =====================================================================
    // STEP 6: LINKED LIST
    // =====================================================================
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    // ---- Singly Linked List ----
    static class SinglyLinkedList {
        Node head;

        void insertAtBeginning(int data) {
            Node n = new Node(data);
            n.next = head;
            head = n;
        }

        void insertAtEnd(int data) {
            Node n = new Node(data);
            if (head == null) {
                head = n;
                return;
            }
            Node cur = head;
            while (cur.next != null)
                cur = cur.next;
            cur.next = n;
        }

        void delete(int key) {
            if (head == null)
                return;
            if (head.data == key) {
                head = head.next;
                return;
            }
            Node cur = head;
            while (cur.next != null && cur.next.data != key)
                cur = cur.next;
            if (cur.next != null)
                cur.next = cur.next.next;
        }

        void traverse() {
            Node cur = head;
            while (cur != null) {
                System.out.print(cur.data + " -> ");
                cur = cur.next;
            }
            System.out.println("null");
        }
    }

    // ---- Doubly Linked List ----
    static class DNode {
        int data;
        DNode prev, next;

        DNode(int data) {
            this.data = data;
        }
    }

    static class DoublyLinkedList {
        DNode head, tail;

        void insertAtEnd(int data) {
            DNode n = new DNode(data);
            if (head == null) {
                head = tail = n;
            } else {
                tail.next = n;
                n.prev = tail;
                tail = n;
            }
        }

        void printForward() {
            for (DNode cur = head; cur != null; cur = cur.next)
                System.out.print(cur.data + " <-> ");
            System.out.println("null");
        }

        void printBackward() {
            for (DNode cur = tail; cur != null; cur = cur.prev)
                System.out.print(cur.data + " <-> ");
            System.out.println("null");
        }
    }

    // ---- Circular Linked List (last node points back to the first) ----
    static class CircularLinkedList {
        Node last;

        void insert(int data) {
            Node n = new Node(data);
            if (last == null) {
                last = n;
                n.next = n;
            } else {
                n.next = last.next;
                last.next = n;
                last = n;
            }
        }

        void traverse() {
            if (last == null)
                return;
            Node cur = last.next;
            do {
                System.out.print(cur.data + " -> ");
                cur = cur.next;
            } while (cur != last.next);
            System.out.println("(back to start)");
        }
    }

    // ---- Floyd's Cycle Detection: slow moves 1 step, fast moves 2 steps ----
    static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast)
                return true;
        }
        return false;
    }

    static void step6LinkedList() {
        title("STEP 6: LINKED LIST");

        SinglyLinkedList list = new SinglyLinkedList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtBeginning(5);
        System.out.print("Singly   : ");
        list.traverse();
        list.delete(20);
        System.out.print("After delete 20: ");
        list.traverse();

        DoublyLinkedList dll = new DoublyLinkedList();
        dll.insertAtEnd(1);
        dll.insertAtEnd(2);
        dll.insertAtEnd(3);
        System.out.print("Doubly forward : ");
        dll.printForward();
        System.out.print("Doubly backward: ");
        dll.printBackward();

        CircularLinkedList cll = new CircularLinkedList();
        cll.insert(1);
        cll.insert(2);
        cll.insert(3);
        System.out.print("Circular : ");
        cll.traverse();

        Node a = new Node(1);
        a.next = new Node(2);
        a.next.next = new Node(3);
        System.out.println("Cycle in 1->2->3? " + hasCycle(a));
        a.next.next.next = a.next; // 3 points back to 2, creating a cycle
        System.out.println("Cycle after linking 3 back to 2? " + hasCycle(a));
    }

    // =====================================================================
    // STEP 7: STACK & QUEUE
    // =====================================================================

    // Stack = LIFO (last in, first out)
    static class ArrayStack {
        int[] data = new int[5];
        int top = -1;

        void push(int v) {
            if (top == data.length - 1) {
                System.out.println("Stack overflow");
                return;
            }
            data[++top] = v;
        }

        int pop() {
            if (top == -1) {
                System.out.println("Stack underflow");
                return -1;
            }
            return data[top--];
        }

        int peek() {
            return top == -1 ? -1 : data[top];
        }

        boolean isEmpty() {
            return top == -1;
        }
    }

    static class LinkedStack {
        Node top;

        void push(int v) {
            Node n = new Node(v);
            n.next = top;
            top = n;
        }

        int pop() {
            if (top == null)
                return -1;
            int v = top.data;
            top = top.next;
            return v;
        }

        boolean isEmpty() {
            return top == null;
        }
    }

    // Queue = FIFO (first in, first out)
    static class ArrayQueue {
        int[] data = new int[5];
        int front = 0, rear = -1, size = 0;

        void enqueue(int v) {
            if (size == data.length) {
                System.out.println("Queue full");
                return;
            }
            data[++rear] = v;
            size++;
        }

        int dequeue() {
            if (size == 0) {
                System.out.println("Queue empty");
                return -1;
            }
            size--;
            return data[front++];
        }
    }

    static class LinkedQueue {
        Node front, rear;

        void enqueue(int v) {
            Node n = new Node(v);
            if (rear == null) {
                front = rear = n;
            } else {
                rear.next = n;
                rear = n;
            }
        }

        int dequeue() {
            if (front == null)
                return -1;
            int v = front.data;
            front = front.next;
            if (front == null)
                rear = null;
            return v;
        }
    }

    // Circular queue reuses empty space using the % operator
    static class CircularQueue {
        int[] data;
        int front = 0, size = 0;

        CircularQueue(int capacity) {
            data = new int[capacity];
        }

        void enqueue(int v) {
            if (size == data.length) {
                System.out.println("Circular queue full");
                return;
            }
            data[(front + size) % data.length] = v;
            size++;
        }

        int dequeue() {
            if (size == 0)
                return -1;
            int v = data[front];
            front = (front + 1) % data.length;
            size--;
            return v;
        }
    }

    static void step7StackAndQueue() {
        title("STEP 7: STACK & QUEUE");

        ArrayStack s = new ArrayStack();
        s.push(1);
        s.push(2);
        s.push(3);
        System.out.println("Array stack peek: " + s.peek() + ", pop: " + s.pop() + ", pop: " + s.pop());

        LinkedStack ls = new LinkedStack();
        ls.push(10);
        ls.push(20);
        System.out.println("Linked stack pop: " + ls.pop() + ", pop: " + ls.pop() + ", empty? " + ls.isEmpty());

        ArrayQueue q = new ArrayQueue();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        System.out.println("Array queue dequeue: " + q.dequeue() + ", " + q.dequeue());

        LinkedQueue lq = new LinkedQueue();
        lq.enqueue(7);
        lq.enqueue(8);
        System.out.println("Linked queue dequeue: " + lq.dequeue() + ", " + lq.dequeue());

        CircularQueue cq = new CircularQueue(3);
        cq.enqueue(1);
        cq.enqueue(2);
        cq.enqueue(3);
        cq.enqueue(4); // full
        System.out.println("Circular dequeue: " + cq.dequeue());
        cq.enqueue(4); // space is reused now
        System.out.println("Circular dequeue order: " + cq.dequeue() + ", " + cq.dequeue() + ", " + cq.dequeue());

        // Deque = add/remove from both ends
        Deque<Integer> dq = new ArrayDeque<>();
        dq.addFirst(1);
        dq.addLast(2);
        dq.addFirst(0);
        System.out.println("Deque: " + dq + " removeFirst=" + dq.removeFirst() + " removeLast=" + dq.removeLast());
    }

    // =====================================================================
    // STEP 8: HASHING
    // =====================================================================

    // Simple HashMap with buckets; collisions handled by chaining (linked list per
    // bucket)
    static class MyHashMap {
        static class Entry {
            int key;
            String value;
            Entry next;

            Entry(int key, String value) {
                this.key = key;
                this.value = value;
            }
        }

        Entry[] buckets = new Entry[4];

        int index(int key) {
            return Math.abs(key) % buckets.length; // hash function
        }

        void put(int key, String value) {
            int i = index(key);
            for (Entry cur = buckets[i]; cur != null; cur = cur.next) {
                if (cur.key == key) { // key already exists, update
                    cur.value = value;
                    return;
                }
            }
            Entry e = new Entry(key, value); // collision? just chain it at the front
            e.next = buckets[i];
            buckets[i] = e;
        }

        String get(int key) {
            for (Entry cur = buckets[index(key)]; cur != null; cur = cur.next) {
                if (cur.key == key)
                    return cur.value;
            }
            return null;
        }

        void printBuckets() {
            for (int i = 0; i < buckets.length; i++) {
                System.out.print("Bucket " + i + ": ");
                for (Entry cur = buckets[i]; cur != null; cur = cur.next) {
                    System.out.print("[" + cur.key + "=" + cur.value + "] ");
                }
                System.out.println();
            }
        }
    }

    static void step8Hashing() {
        title("STEP 8: HASHING");

        // HashSet: stores unique elements
        Set<Integer> set = new HashSet<>(Arrays.asList(1, 2, 2, 3, 3, 3));
        System.out.println("HashSet (duplicates removed): " + set);

        // HashMap: key -> value (example: count characters)
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : "banana".toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        System.out.println("HashMap char count: " + freq);

        // Own HashMap with collisions: keys 1, 5, 9 all land in bucket 1
        MyHashMap map = new MyHashMap();
        map.put(1, "one");
        map.put(5, "five");
        map.put(9, "nine");
        map.put(2, "two");
        map.printBuckets();
        System.out.println("get(5) = " + map.get(5));
    }

    // =====================================================================
    // STEP 9: TREES
    // =====================================================================
    static class TreeNode {
        int data;
        TreeNode left, right;

        TreeNode(int data) {
            this.data = data;
        }
    }

    static void inorder(TreeNode n) { // Left, Root, Right
        if (n == null)
            return;
        inorder(n.left);
        System.out.print(n.data + " ");
        inorder(n.right);
    }

    static void preorder(TreeNode n) { // Root, Left, Right
        if (n == null)
            return;
        System.out.print(n.data + " ");
        preorder(n.left);
        preorder(n.right);
    }

    static void postorder(TreeNode n) { // Left, Right, Root
        if (n == null)
            return;
        postorder(n.left);
        postorder(n.right);
        System.out.print(n.data + " ");
    }

    static void levelOrder(TreeNode root) { // BFS using a queue
        if (root == null)
            return;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode cur = q.poll();
            System.out.print(cur.data + " ");
            if (cur.left != null)
                q.add(cur.left);
            if (cur.right != null)
                q.add(cur.right);
        }
    }

    static int height(TreeNode n) {
        if (n == null)
            return 0;
        return 1 + Math.max(height(n.left), height(n.right));
    }

    // ---- Binary Search Tree: left < root < right ----
    static TreeNode bstInsert(TreeNode root, int key) {
        if (root == null)
            return new TreeNode(key);
        if (key < root.data)
            root.left = bstInsert(root.left, key);
        else if (key > root.data)
            root.right = bstInsert(root.right, key);
        return root;
    }

    static boolean bstSearch(TreeNode root, int key) {
        if (root == null)
            return false;
        if (key == root.data)
            return true;
        return key < root.data ? bstSearch(root.left, key) : bstSearch(root.right, key);
    }

    static TreeNode bstDelete(TreeNode root, int key) {
        if (root == null)
            return null;
        if (key < root.data) {
            root.left = bstDelete(root.left, key);
        } else if (key > root.data) {
            root.right = bstDelete(root.right, key);
        } else {
            if (root.left == null)
                return root.right; // 0 or 1 child
            if (root.right == null)
                return root.left;
            TreeNode min = root.right; // 2 children: use smallest of right subtree
            while (min.left != null)
                min = min.left;
            root.data = min.data;
            root.right = bstDelete(root.right, min.data);
        }
        return root;
    }

    // ---- Min Heap (array based): parent is always smaller than its children ----
    static class MinHeap {
        int[] heap = new int[50];
        int size = 0;

        void insert(int v) {
            heap[size] = v;
            int i = size++;
            while (i > 0 && heap[(i - 1) / 2] > heap[i]) { // bubble up
                int p = (i - 1) / 2;
                int temp = heap[p];
                heap[p] = heap[i];
                heap[i] = temp;
                i = p;
            }
        }

        int extractMin() {
            int min = heap[0];
            heap[0] = heap[--size];
            int i = 0; // bubble down
            while (true) {
                int l = 2 * i + 1, r = 2 * i + 2, smallest = i;
                if (l < size && heap[l] < heap[smallest])
                    smallest = l;
                if (r < size && heap[r] < heap[smallest])
                    smallest = r;
                if (smallest == i)
                    break;
                int temp = heap[i];
                heap[i] = heap[smallest];
                heap[smallest] = temp;
                i = smallest;
            }
            return min;
        }
    }

    // ---- Trie: tree of characters for fast prefix search ----
    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd;
    }

    static class Trie {
        TrieNode root = new TrieNode();

        void insert(String word) {
            TrieNode cur = root;
            for (char c : word.toCharArray()) {
                if (cur.children[c - 'a'] == null)
                    cur.children[c - 'a'] = new TrieNode();
                cur = cur.children[c - 'a'];
            }
            cur.isEnd = true;
        }

        boolean search(String word) {
            TrieNode n = find(word);
            return n != null && n.isEnd;
        }

        boolean startsWith(String prefix) {
            return find(prefix) != null;
        }

        private TrieNode find(String s) {
            TrieNode cur = root;
            for (char c : s.toCharArray()) {
                cur = cur.children[c - 'a'];
                if (cur == null)
                    return null;
            }
            return cur;
        }
    }

    // ---- AVL Tree (basic idea): a BST that rotates itself to stay balanced ----
    static class AVLNode {
        int key, height = 1;
        AVLNode left, right;

        AVLNode(int key) {
            this.key = key;
        }
    }

    static int h(AVLNode n) {
        return n == null ? 0 : n.height;
    }

    static void update(AVLNode n) {
        n.height = 1 + Math.max(h(n.left), h(n.right));
    }

    static AVLNode rotateRight(AVLNode y) {
        AVLNode x = y.left;
        y.left = x.right;
        x.right = y;
        update(y);
        update(x);
        return x;
    }

    static AVLNode rotateLeft(AVLNode x) {
        AVLNode y = x.right;
        x.right = y.left;
        y.left = x;
        update(x);
        update(y);
        return y;
    }

    static AVLNode avlInsert(AVLNode node, int key) {
        if (node == null)
            return new AVLNode(key);
        if (key < node.key)
            node.left = avlInsert(node.left, key);
        else if (key > node.key)
            node.right = avlInsert(node.right, key);
        else
            return node;

        update(node);
        int balance = h(node.left) - h(node.right);

        if (balance > 1 && key < node.left.key)
            return rotateRight(node); // Left-Left
        if (balance < -1 && key > node.right.key)
            return rotateLeft(node); // Right-Right
        if (balance > 1 && key > node.left.key) { // Left-Right
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        if (balance < -1 && key < node.right.key) { // Right-Left
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        return node;
    }

    static void avlPreorder(AVLNode n) {
        if (n == null)
            return;
        System.out.print(n.key + " ");
        avlPreorder(n.left);
        avlPreorder(n.right);
    }

    static void step9Trees() {
        title("STEP 9: TREES");

        // Binary tree creation: 1
        // / \
        // 2 3
        // / \
        // 4 5
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        System.out.print("Inorder    : ");
        inorder(root);
        System.out.print("\nPreorder   : ");
        preorder(root);
        System.out.print("\nPostorder  : ");
        postorder(root);
        System.out.print("\nLevel order: ");
        levelOrder(root);
        System.out.println("\nHeight     : " + height(root));

        // BST
        TreeNode bst = null;
        for (int v : new int[] { 50, 30, 70, 20, 40, 60, 80 }) {
            bst = bstInsert(bst, v);
        }
        System.out.print("BST inorder (sorted): ");
        inorder(bst);
        System.out.println("\nSearch 60: " + bstSearch(bst, 60) + ", Search 99: " + bstSearch(bst, 99));
        bst = bstDelete(bst, 50);
        System.out.print("BST inorder after deleting 50: ");
        inorder(bst);
        System.out.println();

        // Min Heap
        MinHeap heap = new MinHeap();
        for (int v : new int[] { 40, 10, 30, 5, 20 })
            heap.insert(v);
        System.out.print("Min heap extract order: ");
        for (int i = 0; i < 5; i++)
            System.out.print(heap.extractMin() + " ");
        System.out.println();

        // Priority Queue (Java's built-in heap)
        PriorityQueue<Integer> minPq = new PriorityQueue<>();
        PriorityQueue<Integer> maxPq = new PriorityQueue<>(Collections.reverseOrder());
        for (int v : new int[] { 40, 10, 30, 5, 20 }) {
            minPq.add(v);
            maxPq.add(v);
        }
        System.out.println("PriorityQueue min first: " + minPq.poll() + ", max first: " + maxPq.poll());

        // Trie
        Trie trie = new Trie();
        trie.insert("apple");
        trie.insert("app");
        trie.insert("bat");
        System.out.println("Trie search app: " + trie.search("app") + ", search ap: " + trie.search("ap")
                + ", startsWith ap: " + trie.startsWith("ap"));

        // AVL: inserting 10, 20, 30 in a plain BST makes a straight line; AVL rotates
        // it
        AVLNode avl = null;
        for (int v : new int[] { 10, 20, 30, 40, 50, 25 }) {
            avl = avlInsert(avl, v);
        }
        System.out.print("AVL preorder (balanced): ");
        avlPreorder(avl);
        System.out.println();
    }

    // =====================================================================
    // STEP 10: GRAPHS
    // =====================================================================
    static void step10Graphs() {
        title("STEP 10: GRAPHS");

        int n = 5;
        int[][] edges = { { 0, 1 }, { 0, 2 }, { 1, 3 }, { 2, 3 }, { 3, 4 } };

        // Adjacency List
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
        // Adjacency Matrix
        int[][] matrix = new int[n][n];
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]); // undirected
            matrix[e[0]][e[1]] = 1;
            matrix[e[1]][e[0]] = 1;
        }
        System.out.println("Adjacency list  : " + adj);
        System.out.println("Adjacency matrix:");
        for (int[] row : matrix)
            print(row);

        // BFS: level by level using a queue
        System.out.print("BFS from 0: ");
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        visited[0] = true;
        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");
            for (int next : adj.get(node)) {
                if (!visited[next]) {
                    visited[next] = true;
                    q.add(next);
                }
            }
        }

        // DFS: go deep first using recursion
        System.out.print("\nDFS from 0: ");
        dfs(0, adj, new boolean[n]);
        System.out.println();

        // Topological Sort (Kahn's algorithm) on a directed graph
        // Edges: 5->2, 5->0, 4->0, 4->1, 2->3, 3->1
        int v = 6;
        List<List<Integer>> dag = new ArrayList<>();
        for (int i = 0; i < v; i++)
            dag.add(new ArrayList<>());
        int[][] dagEdges = { { 5, 2 }, { 5, 0 }, { 4, 0 }, { 4, 1 }, { 2, 3 }, { 3, 1 } };
        int[] indegree = new int[v];
        for (int[] e : dagEdges) {
            dag.get(e[0]).add(e[1]);
            indegree[e[1]]++;
        }
        Queue<Integer> tq = new LinkedList<>();
        for (int i = 0; i < v; i++) {
            if (indegree[i] == 0)
                tq.add(i);
        }
        System.out.print("Topological order: ");
        while (!tq.isEmpty()) {
            int node = tq.poll();
            System.out.print(node + " ");
            for (int next : dag.get(node)) {
                if (--indegree[next] == 0)
                    tq.add(next);
            }
        }
        System.out.println();

        // Dijkstra: shortest path from source in a weighted graph (no negative weights)
        int[][] wEdges = { { 0, 1, 4 }, { 0, 2, 1 }, { 2, 1, 2 }, { 1, 3, 1 }, { 2, 3, 5 } };
        List<List<int[]>> wg = new ArrayList<>();
        for (int i = 0; i < 4; i++)
            wg.add(new ArrayList<>());
        for (int[] e : wEdges) {
            wg.get(e[0]).add(new int[] { e[1], e[2] });
            wg.get(e[1]).add(new int[] { e[0], e[2] });
        }
        int[] dist = new int[4];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]); // {node, distance}
        pq.add(new int[] { 0, 0 });
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            if (cur[1] > dist[cur[0]])
                continue;
            for (int[] nb : wg.get(cur[0])) {
                int newDist = cur[1] + nb[1];
                if (newDist < dist[nb[0]]) {
                    dist[nb[0]] = newDist;
                    pq.add(new int[] { nb[0], newDist });
                }
            }
        }
        System.out.println("Dijkstra distances from 0: " + Arrays.toString(dist));
    }

    static void dfs(int node, List<List<Integer>> adj, boolean[] visited) {
        visited[node] = true;
        System.out.print(node + " ");
        for (int next : adj.get(node)) {
            if (!visited[next])
                dfs(next, adj, visited);
        }
    }

    // =====================================================================
    // STEP 11: BACKTRACKING (try a choice, recurse, undo the choice)
    // =====================================================================
    static void step11Backtracking() {
        title("STEP 11: BACKTRACKING");

        List<List<Integer>> subsets = new ArrayList<>();
        generateSubsets(new int[] { 1, 2, 3 }, 0, new ArrayList<>(), subsets);
        System.out.println("Subsets of [1,2,3]: " + subsets);

        List<String> perms = new ArrayList<>();
        permute("abc".toCharArray(), 0, perms);
        System.out.println("Permutations of abc: " + perms);
    }

    static void generateSubsets(int[] nums, int idx, List<Integer> cur, List<List<Integer>> result) {
        if (idx == nums.length) {
            result.add(new ArrayList<>(cur));
            return;
        }
        cur.add(nums[idx]); // choose
        generateSubsets(nums, idx + 1, cur, result);
        cur.remove(cur.size() - 1); // un-choose (backtrack)
        generateSubsets(nums, idx + 1, cur, result);
    }

    static void permute(char[] c, int idx, List<String> result) {
        if (idx == c.length) {
            result.add(new String(c));
            return;
        }
        for (int i = idx; i < c.length; i++) {
            swap(c, idx, i);
            permute(c, idx + 1, result);
            swap(c, idx, i); // backtrack
        }
    }

    static void swap(char[] c, int i, int j) {
        char t = c[i];
        c[i] = c[j];
        c[j] = t;
    }

    // =====================================================================
    // STEP 12: DYNAMIC PROGRAMMING (store answers so they are not recomputed)
    // =====================================================================
    static void step12DynamicProgramming() {
        title("STEP 12: DYNAMIC PROGRAMMING");

        int n = 40;
        System.out.println("Fibonacci(" + n + ") memoization : " + fibMemo(n, new long[n + 1]));
        System.out.println("Fibonacci(" + n + ") tabulation  : " + fibTab(n));

        int[] weight = { 1, 3, 4, 5 };
        int[] value = { 1, 4, 5, 7 };
        System.out.println("0/1 Knapsack (capacity 7): " + knapsack(weight, value, 7));
    }

    // Memoization = top-down (recursion + cache)
    static long fibMemo(int n, long[] memo) {
        if (n <= 1)
            return n;
        if (memo[n] != 0)
            return memo[n];
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    // Tabulation = bottom-up (fill a table with loops)
    static long fibTab(int n) {
        if (n <= 1)
            return n;
        long[] dp = new long[n + 1];
        dp[1] = 1;
        for (int i = 2; i <= n; i++)
            dp[i] = dp[i - 1] + dp[i - 2];
        return dp[n];
    }

    // dp[i][w] = best value using first i items with capacity w
    static int knapsack(int[] wt, int[] val, int capacity) {
        int n = wt.length;
        int[][] dp = new int[n + 1][capacity + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i - 1][w]; // skip the item
                if (wt[i - 1] <= w) { // or take it
                    dp[i][w] = Math.max(dp[i][w], val[i - 1] + dp[i - 1][w - wt[i - 1]]);
                }
            }
        }
        return dp[n][capacity];
    }

    // =====================================================================
    // STEP 13: EXTRAS
    // =====================================================================
    static void step13Extras() {
        title("STEP 13: EXTRAS");

        // Euclidean Algorithm (GCD)
        System.out.println("GCD(48, 18) = " + gcd(48, 18) + ", LCM = " + (48 * 18 / gcd(48, 18)));

        // Sieve of Eratosthenes: all primes up to n
        int n = 30;
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i)
                    isPrime[j] = false;
            }
        }
        System.out.print("Primes up to 30: ");
        for (int i = 2; i <= n; i++) {
            if (isPrime[i])
                System.out.print(i + " ");
        }
        System.out.println();

        // Bit Manipulation basics
        int num = 13; // binary 1101
        System.out.println("Binary of 13        : " + Integer.toBinaryString(num));
        System.out.println("Is 13 odd (n & 1)   : " + ((num & 1) == 1));
        System.out.println("Is 16 power of two  : " + isPowerOfTwo(16));
        System.out.println("Set bits in 13      : " + countSetBits(num));
        int[] xorArr = { 4, 1, 2, 1, 2 };
        int single = 0;
        for (int v : xorArr)
            single ^= v; // equal numbers cancel out
        System.out.println("Single number (XOR) : " + single);

        // Greedy: always pick the largest coin that fits
        int[] coins = { 25, 10, 5, 1 };
        int amount = 63, coinCount = 0;
        for (int coin : coins) {
            coinCount += amount / coin;
            amount %= coin;
        }
        System.out.println("Min coins for 63 (greedy): " + coinCount);
    }

    static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    static int countSetBits(int n) {
        int count = 0;
        while (n > 0) {
            count += n & 1;
            n >>= 1;
        }
        return count;
    }
}
