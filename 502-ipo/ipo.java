class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        PriorityQueue<int[]> min = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
         PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());

         for(int i=0;i<profits.length;i++){
            min.add(new int[]{capital[i],profits[i]});
         }
         for(int i=0;i<k;i++){
         while(!min.isEmpty() && min.peek()[0]<=w ){
              int[] curr =min.poll();
              max.add(curr[1]);
         }
          if(max.isEmpty()){
            break;
          }

          w+=max.poll();
         }
         return w;
    }
}