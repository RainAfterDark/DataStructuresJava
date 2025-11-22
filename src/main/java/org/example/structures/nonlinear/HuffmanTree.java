package org.example.structures.nonlinear;

import java.util.HashMap;
import java.util.PriorityQueue;

// TODO: Own implementation of HashMap and PriorityQueue (min heap)
public class HuffmanTree {
    static private class HuffmanNode {
        char data;
        int count;
        HuffmanNode left, right;

        HuffmanNode(char data, int count) {
            this.data = data;
            this.count = count;
        }
    }

    private HuffmanNode root;
    private final HashMap<Character, Integer> freqMap = new HashMap<>();
    private final HashMap<Character, String> codeMap = new HashMap<>();
    private String decodedText, encodedText;

    private void generateFromString(String text) {
        decodedText = text;
        for (char c : text.toCharArray())
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        PriorityQueue<HuffmanNode> pQueue = new PriorityQueue<>(
                (a, b) -> a.count - b.count);
        freqMap.forEach((c, f) -> pQueue.add(new HuffmanNode(c, f)));

        while (pQueue.size() > 1) {
            HuffmanNode left = pQueue.poll();
            HuffmanNode right = pQueue.poll();
            assert right != null;
            HuffmanNode merged = new HuffmanNode('\0',
                    left.count + right.count);
            merged.left = left;
            merged.right = right;
            pQueue.add(merged);
        }
        root = pQueue.poll();
    }

    private void generateCodeTable(HuffmanNode node, StringBuilder code) {
        if (node == null) return;
        if (node.data != '\0')
            codeMap.put(node.data, code.toString());
        if (node.left != null) {
            generateCodeTable(node.left, code.append('0'));
            code.deleteCharAt(code.length() - 1);
        }
        if (node.right != null) {
            generateCodeTable(node.right, code.append('1'));
            code.deleteCharAt(code.length() - 1);
        }
    }

    private void generateEncodedText() {
        StringBuilder encoded = new StringBuilder();
        for (char c : decodedText.toCharArray())
            encoded.append(codeMap.get(c));
        encodedText = encoded.toString();
    }

    public HuffmanTree(String text) {
        generateFromString(text);
        if (root.left != null || root.right != null)
            generateCodeTable(root, new StringBuilder());
        else
            codeMap.put(root.data, "0");
        generateEncodedText();
    }

    public String getDecodedText() {
        return decodedText;
    }

    public String getEncodedText() {
        return encodedText;
    }

    public void printFrequencies() {
        System.out.println(freqMap);
    }

    public void printCodes() {
        System.out.println(codeMap);
    }

    public int getUtf8Size() {
        return decodedText.length() * 8;
    }

    public int getCompressedSize() {
        return encodedText.length();
    }

    public double getCompressionRatio() {
        return 1 - ((double) getCompressedSize() / getUtf8Size());
    }
}
