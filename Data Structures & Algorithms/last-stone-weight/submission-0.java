class Solution {
    private PriorityQueue<Integer> maxHeap;

    public int lastStoneWeight(int[] stones) {
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int stone : stones) {
            maxHeap.offer(stone);
        }

        while (maxHeap.size() > 1) {
            int x = maxHeap.poll(); // x > y in a max heap
            int y = maxHeap.poll();
            if (x >= y) {
                maxHeap.offer(x - y);
            }
        }
        return maxHeap.peek();
    }
    
}
