package com.labs.lab9_1;

public class BinarySearchTree {
    private Node root = null;

    public boolean has(int x) {
        Node current = root;
        while (current != null) {
            if (x == current.key) {
                return true;
            }
            if (x < current.key) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return false;
    }

    public void insert(int x) {
        root = insert(root, x);
    }

    private Node insert(Node node, int x) {
        if (node == null) {
            return new Node(x);
        }
        if (x < node.key) {
            node.left = insert(node.left, x);
        } else if (x > node.key) {
            node.right = insert(node.right, x);
        }
        return node;
    }

    public void delete(int x) {
        root = delete(root, x);
    }

    private Node delete(Node node, int x) {
        if (node == null) {
            return null;
        }

        if (x < node.key) {
            node.left = delete(node.left, x);
            return node;
        }
        if (x > node.key) {
            node.right = delete(node.right, x);
            return node;
        }

        if (node.left == null) {
            return node.right;
        }
        if (node.right == null) {
            return node.left;
        }

        Node minRight = node.right;
        while (minRight.left != null) {
            minRight = minRight.left;
        }
        node.key = minRight.key;
        node.right = delete(node.right, minRight.key);
        return node;
    }

    public Integer next(int x) {
        Node current = root;
        Integer result = null;
        while (current != null) {
            if (current.key > x) {
                result = current.key;
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return result;
    }

    public Integer prev(int x) {
        Node current = root;
        Integer result = null;
        while (current != null) {
            if (current.key < x) {
                result = current.key;
                current = current.right;
            } else {
                current = current.left;
            }
        }
        return result;
    }
}
