package org.example;

import org.example.structures.nonlinear.BinarySearchTree;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        Scanner optScanner = new Scanner(System.in);
        Scanner intScanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nEnter command: ");
            System.out.println("1: Insert");
            System.out.println("2: Delete");
            System.out.println("3: Search");
            System.out.println("4: Exit");
            System.out.print("> ");

            switch (optScanner.nextLine()) {
                case "1":
                    System.out.print("Enter number to insert: ");
                    bst.insert(intScanner.nextInt());
                    System.out.println("BST Updated:");
                    System.out.println(bst);
                    break;
                case "2":
                    System.out.print("Enter number to delete: ");
                    bst.delete(intScanner.nextInt());
                    System.out.println("BST Updated:");
                    System.out.println(bst);
                    break;
                case "3":
                    System.out.print("Enter number to search: ");
                    int n = intScanner.nextInt();
                    boolean exists = bst.search(n);
                    System.out.println(n + " " + (exists ? "exists" : "doesn't exist") + " in the BST");
                    break;
                case "4":
                    System.out.println("Program exiting...");
                    return;
                default:
                    System.out.println("Invalid command!");
                    break;
            }
        }
    }
}