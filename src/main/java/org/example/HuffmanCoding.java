package org.example;

import org.example.structures.nonlinear.HuffmanTree;

import java.util.Scanner;

public class HuffmanCoding {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter text to be encoded: ");
            String text = scanner.nextLine();
            if (text.isEmpty()) return;

            HuffmanTree ht = new HuffmanTree(text);
            System.out.print("Frequencies: ");
            ht.printFrequencies();
            System.out.print("Codes: ");
            ht.printCodes();
            System.out.println("Encoded: " + ht.getEncodedText());
            System.out.println("Size: " + ht.getUtf8Size() + " (UTF-8), " + ht.getCompressedSize() + " (Huffman)");
            System.out.printf("Compression Ratio: %.2f%%\n\n", ht.getCompressionRatio() * 100);
        }
    }
}
