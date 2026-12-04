package com.labs.lab9_2;

// узел дерева, как в 9.1, плюс высота
public class Node {
    int key;
    int height = 1;  // высота поддерева с корнем в этом узле (лист - высота 1)
    Node left;
    Node right;

    public Node(int key) {
        this.key = key;
    }
}
