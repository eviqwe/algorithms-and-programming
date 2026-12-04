package com.labs.lab9_2;

public class AvlTree {
    private Node root = null;

    private int height(Node node) {
        if (node == null) {
            return 0;
        }
        return node.height;
    }

    private void updateHeight(Node node) {
        node.height = Math.max(height(node.left), height(node.right)) + 1;
    }

    private int balance(Node node) {
        return height(node.left) - height(node.right);
    }

    private Node rotateRight(Node y) {
        Node x = y.left;
        Node b = x.right;

        x.right = y;
        y.left = b;

        updateHeight(y);
        updateHeight(x);
        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node b = y.left;

        y.left = x;
        x.right = b;

        updateHeight(x);
        updateHeight(y);
        return y;
    }

    private Node rebalance(Node node) {
        updateHeight(node);
        int bal = balance(node);

        if (bal > 1) {
            if (balance(node.left) < 0) {
                node.left = rotateLeft(node.left);
            }
            return rotateRight(node);
        }

        if (bal < -1) {
            if (balance(node.right) > 0) {
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node);
        }

        return node;
    }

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
        } else {
            return node;
        }
        return rebalance(node);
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
        } else if (x > node.key) {
            node.right = delete(node.right, x);
        } else {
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
        }
        return rebalance(node);
    }
}
