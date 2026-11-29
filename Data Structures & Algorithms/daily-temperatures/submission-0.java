class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> st = new ArrayDeque<>();
        int n = temperatures.length;
        int[] result = new int[n];
        Arrays.fill(result,0);
        st.push(0);
        for(int i=1;i<n;i++){
            while(!st.isEmpty() && temperatures[st.peek()] < temperatures[i]){
                int index = st.pop();
                result[index] = i - index;
            }
            st.push(i);
        }
        return result;
    }
}
