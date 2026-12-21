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
        intervals.sort((a,b) ->  a.start - b.start);
        PriorityQueue<Integer> rooms = new  PriorityQueue<>();
        for(Interval m: intervals){
            // the room that frees up soonest is done before this meeting starts, so reuse it
            if(!rooms.isEmpty() && rooms.peek()<=m.start){
                rooms.poll();
            }
            rooms.offer(m.end);
        }
        return rooms.size();
    }
}
