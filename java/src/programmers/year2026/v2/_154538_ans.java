package programmers.year2026.v2;

public class _154538_ans {
    public int solution(int x, int y, int n) {
        int answer = 0;
        int[] dp = new int[y+1];

        for(int i = x; i <= y; i++) {
            // 변환할 수 없는 값이면 -1로 설정
            if(i != x && dp[i] == 0) {
                dp[i] = -1;
                continue;
            }

            // x에 n을 더한 값
            if(i + n <= y) {
                if(dp[i + n] == 0) {
                    dp[i + n] = dp[i] + 1;
                } else {
                    if(dp[i] + 1 < dp[i + n]) {
                        dp[i + n] = dp[i] + 1;
                    }
                }
            }

            // x에 2를 곱한 값
            if(i * 2 <= y) {
                if(dp[i * 2] == 0) {
                    dp[i * 2] = dp[i] + 1;
                } else {
                    if(dp[i] + 1 < dp[i * 2]) {
                        dp[i * 2] = dp[i] + 1;
                    }
                }
            }

            // x에 3을 곱한 값
            if(i * 3 <= y) {
                if(dp[i * 3] == 0) {
                    dp[i * 3] = dp[i] + 1;
                } else {
                    if(dp[i] + 1 < dp[i * 3]) {
                        dp[i * 3] = dp[i] + 1;
                    }
                }
            }
        }
        return dp[y];
    }
}
