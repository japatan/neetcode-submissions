class MedianFinder {
    private List<Integer> data;

    public MedianFinder() {
        data = new ArrayList<>();
    }
    
    public void addNum(int num) {
        data.add(num);
    }
    
    public double findMedian() {
        Collections.sort(data);
        if (data.size() % 2 == 0) {
            return (data.get(data.size() / 2 - 1) + data.get(data.size() / 2)) / 2.0;
        } else {
            return data.get(data.size() / 2);
        }
    }
}
