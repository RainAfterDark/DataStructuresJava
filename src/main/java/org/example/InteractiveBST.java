package org.example;

import org.example.structures.nonlinear.AVLTree;
import org.example.structures.nonlinear.BinarySearchTree;

import java.util.Scanner;

public class InteractiveBST {
    public static void main(String[] args) {
        BinarySearchTree bst = new AVLTree(); // AVL is an implementation of BinarySearchTree
        Scanner optScanner = new Scanner(System.in);
        Scanner intScanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nEnter command: ");
            System.out.println("0: Insert Node");
            System.out.println("1: Delete Node");
            System.out.println("2: Search Node");
            System.out.println("3: Traverse Inorder");
            System.out.println("4: Traverse Preorder");
            System.out.println("5: Traverse Postorder");
            System.out.println("6: Height of BST");
            System.out.println("7: Minimum Value");
            System.out.println("8: Maximum Value");
            System.out.println("9: Exit");
            System.out.print("> ");

            switch (optScanner.nextLine()) {
                case "0":
                    System.out.print("Enter number to insert: ");
                    bst.insert(intScanner.nextInt());
                    System.out.println("BST Updated:");
                    System.out.println(bst);
                    break;
                case "1":
                    System.out.print("Enter number to delete: ");
                    bst.delete(intScanner.nextInt());
                    System.out.println("BST Updated:");
                    System.out.println(bst);
                    break;
                case "2":
                    System.out.print("Enter number to search: ");
                    int n = intScanner.nextInt();
                    boolean exists = bst.search(n);
                    System.out.println("BST:\n" + bst);
                    System.out.println(n + " " + (exists ? "exists" : "doesn't exist") + " in the BST");
                    break;
                case "3":
                    bst.traverseInOrder();
                    break;
                case "4":
                    bst.traversePreOrder();
                    break;
                case "5":
                    bst.traversePostOrder();
                    break;
                case "6":
                    System.out.println("BST:\n" + bst);
                    System.out.println("Height: " + bst.getHeight());
                    break;
                case "7":
                    System.out.println("Minimum Value: " + bst.getMinValue());
                    break;
                case "8":
                    System.out.println("Maximum Value: " + bst.getMaxValue());
                    break;
                case "9":
                    System.out.println("Program exiting...");
                    return;
                default:
                    System.out.println("Invalid command!");
                    break;
            }
        }
    }
}
