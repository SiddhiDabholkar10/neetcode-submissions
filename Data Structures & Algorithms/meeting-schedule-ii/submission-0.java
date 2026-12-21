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
        int n = intervals.size();
        int[] start = new int[n];
        int[] end = new int[n];
        for(int i=0;i<n;i++){
            start[i] = intervals.get(i).start;
            end[i] = intervals.get(i).end;
        }
        Arrays.sort(start);
        Arrays.sort(end);
        int res = 0;
        int count = 0;
        int s = 0;
        int e = 0;
        while(s<n){
            //if meeting starts before ending of another meeting
            if(start[s] < end[e]){
                //increase count and move s ahead
                s++;
                count++;
                
            }
            
            //if meeting starts after or when another meeting ends
            else{
                e++;
                //a meeting ended so count to meeting rooms required reduced by 1
                count--;
            }
            res = Math.max(res,count);
        }
        return res;

    }
}
