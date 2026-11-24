/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */
class Solution {
    public int minMeetingRooms(List<Interval> intervals) {

        TreeMap<Integer, Integer> events = new TreeMap<>();

        // Step 1: Store start and end events
        for (Interval interval : intervals) {

            int startPoint = interval.start;
            int endPoint = interval.end;

            events.put(startPoint, events.getOrDefault(startPoint, 0) + 1);

            events.put(endPoint, events.getOrDefault(endPoint, 0) - 1);
        }

        // Step 2: Find maximum overlapping meetings
        int result = 0;
        int count = 0;

        for (int value : events.values()) {

            count += value;

            result = Math.max(result, count);
        }

        return result;
    }
}
