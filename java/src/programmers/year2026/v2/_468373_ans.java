package programmers.year2026.v2;

import java.util.*;

public class _468373_ans {
    private static int n, max;
    private static List<Node>[] graph;
    static void main() {

    }

    public int solution(int n, int infection, int[][] edges, int k) {
        this.n = n;
        graph = new List[n + 1];
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] edge : edges) {
            int x = edge[0], y = edge[1], no = edge[2];
            graph[x].add(new Node(y, no));
            graph[y].add(new Node(x, no));
        }
        long[] mask = new long[2];
        visit(mask, infection);
        dfs(0, k, 0, mask);
        return max;
    }

    private void dfs(int d, int k, int prev, long[] mask) {
        if (d == k) {
            max = Math.max(max, Long.bitCount(mask[0]) + Long.bitCount(mask[1]));
            return;
        }
        for (int no = 1; no <= 3; no++) {
            if (no == prev) continue;
            dfs(d + 1, k, no, spread(mask, no));
        }
    }

    private static long[] spread(long[] mask, int no) {
        long[] next = mask.clone();
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            if (isVisited(mask, i)) queue.add(i);
        }
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            for (Node nd : graph[cur]) {
                if (nd.no != no || isVisited(next, nd.to)) continue;
                visit(next, nd.to);
                queue.add(nd.to);
            }
        }
        return next;
    }

    private static boolean isVisited(long[] mask, int i) {
        return (mask[(i - 1) >> 6] & (1L << ((i - 1) & 63))) != 0;
    }

    private static void visit(long[] mask, int i) {
        mask[(i - 1) >> 6] |= 1L << ((i - 1) & 63);
    }

    class Node {
        int to, no;

        Node(int to, int no) {
            this.to = to;
            this.no = no;
        }
    }
}

