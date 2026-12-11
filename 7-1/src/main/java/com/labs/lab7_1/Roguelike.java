package com.labs.lab7_1;

public class Roguelike {
    private int maxCoins;
    private String path;

    public void solve(int[][] field) {
        int n = field.length;
        int m = field[0].length;

        int[][] dp = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i == 0 && j == 0) {
                    dp[i][j] = field[i][j];
                } else if (i == 0) {
                    dp[i][j] = dp[i][j - 1] + field[i][j];
                } else if (j == 0) {
                    dp[i][j] = dp[i - 1][j] + field[i][j];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]) + field[i][j];
                }
            }
        }

        maxCoins = dp[n - 1][m - 1];

        StringBuilder sb = new StringBuilder();
        int i = n - 1;
        int j = m - 1;
        while (i > 0 || j > 0) {
            if (i == 0) {
                sb.append('R');
                j--;
            } else if (j == 0) {
                sb.append('D');
                i--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                sb.append('D');
                i--;
            } else {
                sb.append('R');
                j--;
            }
        }

        path = sb.reverse().toString();
    }

    public int getMaxCoins() {
        return maxCoins;
    }

    public String getPath() {
        return path;
    }
}
