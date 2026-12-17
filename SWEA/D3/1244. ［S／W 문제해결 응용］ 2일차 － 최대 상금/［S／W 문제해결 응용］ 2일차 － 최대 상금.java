import java.io.*;
import java.util.*;

public class Solution {
    static char[] arr;
    static int N, K, max;
    static HashSet<String> visited;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        for (int tc = 1; tc <= T; tc++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            arr = st.nextToken().toCharArray();
            N = arr.length;
            K = Integer.parseInt(st.nextToken());
            max = 0;
            visited = new HashSet<>();
            dfs(0);

            sb.append("#").append(tc).append(" ").append(max).append("\n");
        }
        System.out.print(sb);
    }

    static void dfs(int depth) {
        // 중복 탐색 방지
        String key = new String(arr) + "_" + depth;

        if (!visited.add(key)) {
            return;
        }

        // 교환 횟수를 모두 사용한 경우
        if (depth == K) {
            max = Math.max(max, Integer.parseInt(new String(arr)));
            return;
        }

        // 교환 가능한 모든 조합 탐색
        for (int i = 0; i < N - 1; i++) {
            for (int j = i + 1; j < N; j++) {
                swap(i, j);
                dfs(depth + 1);
                swap(i, j);
            }
        }
    }

    static void swap(int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}