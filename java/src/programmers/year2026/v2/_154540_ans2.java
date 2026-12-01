package programmers.year2026.v2;

import java.util.PriorityQueue;

public class _154540_ans2 {
    private static boolean[][] visited;
    private static char[][] map;
    private static PriorityQueue<Integer> pq;

    private static int[] dx = {0, -1, 0, 1};
    private static int[] dy = {-1, 0, 1, 0};

    public static int[] solution(String[] maps) {
        visited = new boolean[maps.length][maps[0].length()];
        map = new char[maps.length][maps[0].length()];
        pq = new PriorityQueue<>();

        for (int i = 0; i < maps.length; i++) {
            map[i] = maps[i].toCharArray();
        }

        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[0].length; j++) {
                if (!visited[i][j] && Character.isDigit(map[i][j])) {
                    visited[i][j] = true;

                    int score = dfs(i, j, map[i][j] - '0');
                    pq.offer(score);
                }
            }
        }

        if (pq.isEmpty()) {
            return new int[]{-1};
        }

        int[] answer = new int[pq.size()];

        for (int i = 0; i < answer.length; i++) {
            answer[i] = pq.poll();
        }

        return answer;
    }

    private static int dfs(int x, int y, int score) {

        for (int i = 0; i < 4; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];

            if (nx >= 0 && ny >= 0
                    && nx < map.length
                    && ny < map[0].length
                    && Character.isDigit(map[nx][ny])) {

                if (!visited[nx][ny]) {
                    visited[nx][ny] = true;
                    score += dfs(nx, ny, map[nx][ny] - '0');
                }
            }
        }

        return score;
    }

}
