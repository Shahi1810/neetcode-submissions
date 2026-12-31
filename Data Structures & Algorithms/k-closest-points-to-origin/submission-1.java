class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(b[0]*b[0] + b[1]*b[1],a[0]*a[0] + a[1]*a[1])
        );
        int[][] ans = new int[k][2];

        for(int[] arr : points){
            pq.add(arr);
            if(pq.size()>k){
                pq.poll();
            }
        }

        for(int i=0;i<k;i++){
            ans[i]=pq.poll();
        }

        return ans;
    }
}
