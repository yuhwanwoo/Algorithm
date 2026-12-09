package programmers.year2026.v2;

public class _135807_ans {
    static void main() {

    }
    public int solution(int[] arrayA, int[] arrayB) {
        int answer = 0;

        // 1. 각 배열 전체의 최대공약수 구하기
        int gcdA = getArrayGcd(arrayA);
        int gcdB = getArrayGcd(arrayB);

        // 2. gcdA로 arrayB의 모든 원소를 나눌 수 없는지 확인
        if (cannotDivideAny(gcdA, arrayB)) {
            answer = Math.max(answer, gcdA);
        }

        // 3. gcdB로 arrayA의 모든 원소를 나눌 수 없는지 확인
        if (cannotDivideAny(gcdB, arrayA)) {
            answer = Math.max(answer, gcdB);
        }

        return answer;
    }

    // 배열의 모든 원소에 대한 최대공약수 계산
    private int getArrayGcd(int[] arr) {
        int result = arr[0];
        for (int i = 1; i < arr.length; i++) {
            result = gcd(result, arr[i]);
        }
        return result;
    }

    // 유클리드 호제법을 이용한 두 수의 최대공약수 계산
    private int gcd(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    // target 배열의 원소 중 divisor로 나누어떨어지는 수가 하나도 없으면 true 반환
    private boolean cannotDivideAny(int divisor, int[] target) {
        for (int num : target) {
            if (num % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
