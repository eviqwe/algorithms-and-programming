package com.labs.lab9_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BinarySearchTree tree = new BinarySearchTree();

        // сюда копим ответы, чтобы вывести их все вместе в конце, как в примере
        StringBuilder sb = new StringBuilder();

        // читаем команды по строкам, пока они не закончатся
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();

            // пустая строка - конец ввода (просто нажать Enter)
            if (line.isEmpty()) {
                break;
            }

            // делим строку по пробелу: "insert 5" -> ["insert", "5"]
            String[] parts = line.split(" ");
            String command = parts[0];
            int x = Integer.parseInt(parts[1]);

            if (command.equals("insert")) {
                tree.insert(x);
            } else if (command.equals("delete")) {
                tree.delete(x);
            } else if (command.equals("has")) {
                if (tree.has(x)) {
                    sb.append("t\n");
                } else {
                    sb.append("f\n");
                }
            } else if (command.equals("next")) {
                Integer result = tree.next(x);
                // в условии не сказано, что печатать, если ответа нет, печатаем none
                if (result == null) {
                    sb.append("none\n");
                } else {
                    sb.append(result).append("\n");
                }
            } else if (command.equals("prev")) {
                Integer result = tree.prev(x);
                if (result == null) {
                    sb.append("none\n");
                } else {
                    sb.append(result).append("\n");
                }
            }
        }

        System.out.print(sb);
        scanner.close();
    }
}
