package programmers.year2026.v2;

import java.util.Comparator;
import java.util.PriorityQueue;

public class _176962 {
    static void main() {
        String[][] items = {
                {"korean", "11:40", "30"},
                {"english", "12:10", "20"},
                {"math", "12:30", "40"}
        };
        solution(items);
    }

    public static String[] solution(String[][] plans) {
        String[] answer = {};
        PriorityQueue<TimeKey> queue = new PriorityQueue<>();
        PriorityQueue<TimeKey> delayQueue = new PriorityQueue<>();
        for (String[] plan : plans) {

        }
        return answer;
    }

    static class TimeKey implements Comparator<TimeKey> {
        int time;
        int weight;
        String name;

        public TimeKey(int time, int weight, String name) {
            this.time = time;
            this.weight = weight;
            this.name = name;
        }

        @Override
        public int compare(TimeKey o1, TimeKey o2) {
            return Integer.compare(o1.time, o2.time);
        }
    }
}
