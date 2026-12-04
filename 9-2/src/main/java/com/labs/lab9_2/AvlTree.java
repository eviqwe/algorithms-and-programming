package com.labs.lab9_2;

// AVL-дерево = дерево поиска из 9.1 + балансировка
// правило AVL: у каждого узла высоты левого и правого поддерева отличаются не больше чем на 1
// после insert и delete проверяем это правило и, если оно нарушено, делаем повороты
public class AvlTree {
    private Node root = null;

    // ---------- вспомогательное для балансировки ----------

    // высота поддерева (у пустого 0)
    private int height(Node node) {
        if (node == null) {
            return 0;
        }
        return node.height;
    }

    // пересчитать высоту узла по высотам детей
    private void updateHeight(Node node) {
        node.height = Math.max(height(node.left), height(node.right)) + 1;
    }

    // баланс: высота слева минус высота справа
    // больше 1 - перекос влево, меньше -1 - перекос вправо
    private int balance(Node node) {
        return height(node.left) - height(node.right);
    }

    // правый поворот:
    //       y            x
    //      / \          / \
    //     x   C   ->   A   y
    //    / \              / \
    //   A   B            B   C
    private Node rotateRight(Node y) {
        Node x = y.left;
        Node b = x.right;

        x.right = y;
        y.left = b;

        // сначала y, потому что теперь он ниже x
        updateHeight(y);
        updateHeight(x);
        return x;  // x - новый корень этого поддерева
    }

    // левый поворот (зеркально правому):
    //     x                y
    //    / \              / \
    //   A   y     ->     x   C
    //      / \          / \
    //     B   C        A   B
    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node b = y.left;

        y.left = x;
        x.right = b;

        updateHeight(x);
        updateHeight(y);
        return y;
    }

    // проверяем узел и, если он перекошен, выравниваем поворотами
    private Node rebalance(Node node) {
        updateHeight(node);
        int bal = balance(node);

        // перекос влево
        if (bal > 1) {
            // если у левого ребенка перекос вправо - сначала выпрямляем его (случай "левый-правый")
            if (balance(node.left) < 0) {
                node.left = rotateLeft(node.left);
            }
            return rotateRight(node);
        }

        // перекос вправо
        if (bal < -1) {
            // если у правого ребенка перекос влево - сначала выпрямляем его (случай "правый-левый")
            if (balance(node.right) > 0) {
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node);
        }

        // все в порядке
        return node;
    }

    // ---------- has, next, prev - точно такие же, как в 9.1 ----------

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

    // ---------- insert - как в 9.1, только в конце rebalance ----------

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
            return node;  // такой ключ уже есть
        }
        // после вставки на обратном пути проверяем каждый узел
        return rebalance(node);
    }

    // ---------- delete - как в 9.1, только в конце rebalance ----------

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
            // нашли узел, те же 3 случая, что в 9.1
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
        // после удаления на обратном пути проверяем каждый узел
        return rebalance(node);
    }
}
