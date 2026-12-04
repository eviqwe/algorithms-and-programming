package com.labs.lab9_1;

// двоичное дерево поиска без балансировки
// правило: у каждого узла слева ключи меньше, справа ключи больше
public class BinarySearchTree {
    private Node root = null;

    // ---------- has ----------

    public boolean has(int x) {
        Node current = root;
        while (current != null) {
            if (x == current.key) {
                return true;
            }
            // меньше - ищем слева, больше - справа
            if (x < current.key) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return false;
    }

    // ---------- insert ----------

    public void insert(int x) {
        root = insert(root, x);
    }

    // вставляет x в поддерево с корнем node и возвращает новый корень этого поддерева
    private Node insert(Node node, int x) {
        // дошли до пустого места - тут и создаем узел
        if (node == null) {
            return new Node(x);
        }
        if (x < node.key) {
            node.left = insert(node.left, x);
        } else if (x > node.key) {
            node.right = insert(node.right, x);
        }
        // если x == node.key, то такой ключ уже есть, ничего не делаем
        return node;
    }

    // ---------- delete ----------

    public void delete(int x) {
        root = delete(root, x);
    }

    // удаляет x из поддерева с корнем node и возвращает новый корень этого поддерева
    private Node delete(Node node, int x) {
        // ключа нет - ничего не делаем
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

        // нашли узел, который надо удалить. 3 случая:

        // 1) нет левого ребенка - на место узла встает правый (или null, если детей нет вообще)
        if (node.left == null) {
            return node.right;
        }
        // 2) нет правого ребенка - на место узла встает левый
        if (node.right == null) {
            return node.left;
        }

        // 3) есть оба ребенка
        // берем самый маленький ключ из правого поддерева (он больше всех слева и меньше всех справа)
        Node minRight = node.right;
        while (minRight.left != null) {
            minRight = minRight.left;
        }
        // ставим его ключ на место удаляемого
        node.key = minRight.key;
        // и удаляем этот ключ из правого поддерева (у него нет левого ребенка, так что это случай 1)
        node.right = delete(node.right, minRight.key);
        return node;
    }

    // ---------- next ----------

    // минимальный ключ, строго больший x. null, если такого нет
    public Integer next(int x) {
        Node current = root;
        Integer result = null;
        while (current != null) {
            if (current.key > x) {
                // подходит, запоминаем, но может, есть поменьше - идем влево
                result = current.key;
                current = current.left;
            } else {
                // слишком маленький - идем вправо
                current = current.right;
            }
        }
        return result;
    }

    // ---------- prev ----------

    // максимальный ключ, строго меньший x. null, если такого нет
    public Integer prev(int x) {
        Node current = root;
        Integer result = null;
        while (current != null) {
            if (current.key < x) {
                // подходит, запоминаем, но может, есть побольше - идем вправо
                result = current.key;
                current = current.right;
            } else {
                // слишком большой - идем влево
                current = current.left;
            }
        }
        return result;
    }
}
