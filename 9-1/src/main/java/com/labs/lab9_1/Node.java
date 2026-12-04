package com.labs.lab9_1;

// узел дерева
public class Node {
    int key;
    Node left;   // слева все ключи меньше
    Node right;  // справа все ключи больше

    public Node(int key) {
        this.key = key;
    }
}
