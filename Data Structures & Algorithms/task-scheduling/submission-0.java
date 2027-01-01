class Solution {
    public int leastInterval(char[] tasks, int n) {
        //since tasks are repetitive and identical ones need to be completed after n cycles
        //we should track down the amount of the tasks that are repetitive and put them for
        //cooldown for saving the tasks for later

        //use max-heap for the storing the counts of the tasks, use normal queues for
        //storing the tasks for cooling down with time at which they are ready

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int[] f = new int[26];
        
        for(char c : tasks){
            f[c - 'A']++;
        }

        for(int count : f){
            if(count > 0){
                pq.add(count);
            }
        }

        Queue<int[]> cq = new ArrayDeque<>();
        int t=0;
        while(!cq.isEmpty() || !pq.isEmpty()){
            t++;
            
            if(!pq.isEmpty()){
                int rem = pq.poll()-1;
            
                if(rem>0){
                    int readyTime = t+n;
                    cq.add(new int[]{rem,readyTime});
                }
            }
            
            if(!cq.isEmpty() && cq.peek()[1]==t){
                pq.add(cq.poll()[0]);
            }
        }
        return t;
    }
}
