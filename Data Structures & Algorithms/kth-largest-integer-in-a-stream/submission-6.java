class KthLargest {
    private PriorityQueue<Integer> minHeap;
    private int k;
    public KthLargest(int k, int[] nums) {
        this.minHeap = new PriorityQueue<>();
        this.k=k;
        for(int num : nums){
            minHeap.offer(num);
            if(minHeap.size()>k){
                minHeap.poll();
            }
        }
    }
    
    public int add(int val) {
        minHeap.offer(val);
        if(minHeap.size()>k){
            minHeap.poll();
        }
        System.out.println(minHeap.peek());
        return minHeap.peek();
        
    }
}
//kth largest, take min heap, keep adding elements in heap, and remove from heap when size of heap is greater than k (So heap keeps the the largest k elements). Return heap peek which is kth largest.
//TC = n log(k);
//SC = log(k);