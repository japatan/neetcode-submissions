class MedianFinder {
    private Queue<Integer> smallHeap;
    private Queue<Integer> largeHeap;

    public MedianFinder() {
        smallHeap = new PriorityQueue<>();
        largeHeap = new PriorityQueue<>(Collections.reverseOrder());
    }
    
    public void addNum(int num) {
        // Insert into the upper half
        smallHeap.offer(num);

        // Move smallest element from upper to lower half
        largeHeap.offer(smallHeap.poll());

        // Keep upper half at least as large as lower half
        if (largeHeap.size() > smallHeap.size()) {
            smallHeap.offer(largeHeap.poll());
        }
        
    }
    
    public double findMedian() {
        if (smallHeap.size() == largeHeap.size()) {
            return (largeHeap.peek() + smallHeap.peek()) / 2.0;
        } else if (smallHeap.size() > largeHeap.size()) {
            return (double) smallHeap.peek();
        } else {
            return (double) largeHeap.peek();
        }
    }
}
