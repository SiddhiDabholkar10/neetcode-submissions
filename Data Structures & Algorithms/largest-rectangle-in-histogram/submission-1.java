class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<Integer> st = new ArrayDeque<>();  //keeps indexes
        int maxArea =0;
        int n = heights.length;
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()]>heights[i]){
                // val at index is smaller
                int popped_index = st.pop();
                int nse = i;
                int pse = st.isEmpty()? -1: st.peek();
                maxArea = Math.max(maxArea, heights[popped_index]*(nse-pse-1));
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int popped_index = st.pop();
            int nse = n;
            int pse = st.isEmpty()? -1: st.peek();
            maxArea = Math.max(maxArea,  heights[popped_index] *(nse-pse-1));
        }
        return maxArea;
        
    }
}
