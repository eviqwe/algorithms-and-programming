package com.labs.lab7_1;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        String folder = "";
        if (!new File("roguelike-input.csv").exists()) {
            folder = "7-1/";
        }

        BufferedReader reader = new BufferedReader(new FileReader(folder + "roguelike-input.csv"));

        List<String> lines = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (!line.isEmpty()) {
                lines.add(line);
            }
        }
        reader.close();

        int n = lines.size();
        int m = lines.get(0).split(";").length;
        int[][] field = new int[n][m];
        for (int i = 0; i < n; i++) {
            String[] parts = lines.get(i).split(";");
            for (int j = 0; j < m; j++) {
                field[i][j] = Integer.parseInt(parts[j].trim());
            }
        }

        Roguelike roguelike = new Roguelike();
        roguelike.solve(field);

        PrintWriter writer = new PrintWriter(new FileWriter(folder + "roguelike-output.txt"));
        writer.println(roguelike.getMaxCoins());
        writer.println(roguelike.getPath());
        writer.close();
    }
}
