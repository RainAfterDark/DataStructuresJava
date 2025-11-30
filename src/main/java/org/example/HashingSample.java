package org.example;

import java.util.LinkedList;

class KeyNode {
    private int data;

    KeyNode() { data = 0; }
    KeyNode(int d) { data = d; }

    public int getData() { return data; }
    public void setData(int data) { this.data = data; }

    @Override
    public String toString() {
        return "KeyNode{" + "data=" + data + '}';
    }
}

public class HashingSample {
    public static LinkedList[] HTable = new LinkedList[10];

    // We use a simple KeyNode array, not an array of Lists
    public static KeyNode[] closedTable = new KeyNode[10];

    // --- Helper to reset the closed table between tests ---
    public static void clearClosedTable() {
        closedTable = new KeyNode[10];
    }


    // Linked List Chaining
    public static void insert_byChaining(int x) {
        int hFunction = x % HTable.length;
        if (HTable[hFunction] == null) {
            LinkedList<KeyNode> ListNode = new LinkedList<>();
            ListNode.add(new KeyNode(x));
            HTable[hFunction] = ListNode;
        } else {
            HTable[hFunction].add(new KeyNode(x));
        }
    }


    // Linear Probing
    // Formula: (hash(x) + i) % size
    public static void insert_LinearProbing(int x) {
        int hFunction = x % closedTable.length;
        int i = 0;

        // Loop until we find an empty spot (null)
        // We limit i < closedTable.length to prevent infinite loops if full
        while (closedTable[(hFunction + i) % closedTable.length] != null && i < closedTable.length) {
            i++;
        }

        if (i < closedTable.length) {
            closedTable[(hFunction + i) % closedTable.length] = new KeyNode(x);
        } else {
            System.out.println("Error: Table is full, cannot insert " + x);
        }
    }


    // Quadratic Probing
    // Formula: (hash(x) + i*i) % size
    public static void insert_QuadraticProbing(int x) {
        int hFunction = x % closedTable.length;
        int i = 0;

        // Try probing: index, index+1^2, index+2^2...
        while (closedTable[(hFunction + (i * i)) % closedTable.length] != null && i < closedTable.length) {
            i++;
        }

        if (i < closedTable.length) {
            closedTable[(hFunction + (i * i)) % closedTable.length] = new KeyNode(x);
        } else {
            System.out.println("Error: Could not find spot for " + x);
        }
    }


    // Double Hashing
    // Formula: (h1(x) + i * h2(x)) % size
    public static void insert_DoubleHashing(int x) {
        int size = closedTable.length;
        int h1 = x % size;

        // h2 must be non-zero and relatively prime to table size.
        // Common formula: Prime - (x % Prime). Since size is 10, let's use Prime = 7.
        int h2 = 7 - (x % 7);

        int i = 0;

        while (closedTable[(h1 + (i * h2)) % size] != null && i < size) {
            i++;
        }

        if (i < size) {
            closedTable[(h1 + (i * h2)) % size] = new KeyNode(x);
        } else {
            System.out.println("Error: Could not find spot for " + x);
        }
    }
    
    public static void display() {
        System.out.println("--- Open Hashing (Chaining) ---");
        for (int i = 0; i < HTable.length; i++) {
            LinkedList<KeyNode> ListNode = HTable[i];
            if (ListNode != null) {
                System.out.print("[" + i + "] => ");
                for (KeyNode node : ListNode) {
                    System.out.print(node + " ");
                }
                System.out.println();
            }
        }
        System.out.println();
    }
    
    public static void displayClosed() {
        for (int i = 0; i < closedTable.length; i++) {
            if (closedTable[i] != null) {
                System.out.println("[" + i + "] => " + closedTable[i]);
            } else {
                System.out.println("[" + i + "] => null");
            }
        }
        System.out.println();
    }

    public static void main(String args[]) {
        int[] keys = {38, 18, 21, 13, 15, 22, 56, 23, 33};

        // 1. Test Chaining (Original)
        for (int k : keys) insert_byChaining(k);
        display();

        // 2. Test Linear Probing
        clearClosedTable(); // Reset table
        System.out.println("--- Linear Probing ---");
        for (int k : keys) insert_LinearProbing(k);
        displayClosed();

        // 3. Test Quadratic Probing
        clearClosedTable(); // Reset table
        System.out.println("--- Quadratic Probing ---");
        for (int k : keys) insert_QuadraticProbing(k);
        displayClosed();

        // 4. Test Double Hashing
        clearClosedTable(); // Reset table
        System.out.println("--- Double Hashing ---");
        for (int k : keys) insert_DoubleHashing(k);
        displayClosed();
    }
}