class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
         List<List<Integer>> adj  =new ArrayList<>();
        for(int i=0;i<numCourses;i++) adj.add(new ArrayList<>());
        int[] deg = new int[numCourses];
        for(int[] pre:prerequisites){
            adj.get(pre[1]).add(pre[0]);
            deg[pre[0]]++;
        }
        int[] ans = new int[numCourses];
        int k=0;
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<deg.length;i++){
            if(deg[i]==0){ q.add(i);
                ans[k]=i;
                k++;
            }

        }
       
        
        while(!q.isEmpty()){
            int node =q.poll();

            for(int v:adj.get(node)){
                deg[v]--;
                if(deg[v]==0){ q.add(v);
                  ans[k]=v; k++;
                }
            }
        }
        return k==numCourses ? ans :new int[0];
    }
}