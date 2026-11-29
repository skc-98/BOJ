class Solution {
    public int[] solution(int n) {
        int[][] d = new int[n][n];
        int[] answer = new int[n * (n + 1) / 2];
        int x = -1, y = 0, num = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                if (i % 3 == 0) {
                    x++;
                } else if (i % 3 == 1) {
                    y++;
                } else {
                    x--;
                    y--;
                }
                d[x][y] = num++;
            }
        }
        int idx = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                answer[idx++] = d[i][j];
            }
        }
        return answer;
    }
}