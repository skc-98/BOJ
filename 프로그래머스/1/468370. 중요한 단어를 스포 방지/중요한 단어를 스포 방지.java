import java.util.*;

class Solution {
    public int solution(String message, int[][] spoiler_ranges) {
        int answer = 0;
        boolean[] check = new boolean[message.length()];
        Set<String> normal = new HashSet<>();
        Set<String> spoiler = new HashSet<>();
        for (int i = 0; i < spoiler_ranges.length; i++) {
            for (int j = spoiler_ranges[i][0]; j <= spoiler_ranges[i][1]; j++) {
                check[j] = true;
            }
        }
        String[] words = message.split(" ");
        int idx = 0;
        for (int i = 0; i < words.length; i++) {
            boolean flag = false;
            for (int j = 0; j < words[i].length(); j++) {
                if (check[idx + j]) {
                    flag = true;
                    break;
                }
            }
            if (flag) {
                spoiler.add(words[i]);
            } else {
                normal.add(words[i]);
            }
            idx += words[i].length() + 1;
        }
        spoiler.removeAll(normal);
        answer = spoiler.size();
        return answer;
    }
}