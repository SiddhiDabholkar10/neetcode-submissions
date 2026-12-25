class MedianFinder {
    PriorityQueue<Integer> lower = new PriorityQueue<>((a,b) -> Integer.compare(b,a));
    PriorityQueue<Integer> upper = new PriorityQueue<>();
    
    public MedianFinder() {
        
    }
    
    public void addNum(int num) {
        if(lower.isEmpty() || num < lower.peek())  lower.offer(num);
        else upper.offer(num);

        //rebalance
        if(lower.size() > upper.size() + 1) upper.offer(lower.poll());
        else if(upper.size() > lower.size()) lower.offer(upper.poll());
    }
    
    public double findMedian() {
        if(lower.size() == upper.size()) return ((double) lower.peek() + upper.peek())/2;
        return lower.peek();
    }
}
