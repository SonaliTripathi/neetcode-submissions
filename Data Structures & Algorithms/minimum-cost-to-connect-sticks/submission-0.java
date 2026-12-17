class Solution {
    public int connectSticks(int[] sticks) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int cost=0;
        for(int stick : sticks){
            pq.offer(stick);
        }
        while(pq.size()>1){
            int a = pq.poll();
            int b = pq.poll();
            cost = cost+a+b;
            pq.offer(a+b);
        }
        return cost;
    }
}
//nlogn
//n

//for loop - Add in pq
//while-q.size()>1
//int a =q.poll(), int b = q.poll()
//int sum = a+b, cost=cost+sum
//q.offer sum;
//if(q.size==1){return cost}