class Solution {
    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        int mod=1000000007;
        int[][] eng = new int[n][2];
        for(int i=0;i<n;i++){
            eng[i][0]=speed[i];
            eng[i][1]=efficiency[i];
        }
        Arrays.sort(eng,(a,b)->Integer.compare(b[1],a[1]));
        PriorityQueue<Integer> pq =new PriorityQueue<>();
        long ans=0;
        long sum=0;
        for(int i=0;i<n;i++){
            int sp=eng[i][0];
            int eff=eng[i][1];

            sum+=sp;
            pq.add(sp);
            if(pq.size()>k){
                sum-=pq.poll();
            }
            long max=sum*eff;
            ans=Math.max(ans,max);
        }
      return (int)(ans%mod);
    }
}