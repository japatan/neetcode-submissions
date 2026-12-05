class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue(Collections.reverseOrder());
        for (int num : nums) {
            maxHeap.offer(num);
        }
        for (int i = 1; i < k; i++) {
            if (i == k) {
                return maxHeap.poll();
            }
            maxHeap.poll();
        }
        return maxHeap.poll();
    }
}
