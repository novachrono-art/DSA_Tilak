class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj  =new ArrayList<>();
        for(int i=0;i<numCourses;i++) adj.add(new ArrayList<>());
        int[] deg = new int[numCourses];
        for(int[] pre:prerequisites){
            adj.get(pre[1]).add(pre[0]);
            deg[pre[0]]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<deg.length;i++){
            if(deg[i]==0) q.add(i);
        }

        int ct=0;
        while(!q.isEmpty()){
            int node =q.poll();
            ct++;

            for(int v:adj.get(node)){
                deg[v]--;
                if(deg[v]==0) q.add(v);
            }
        }
        return ct==numCourses;
    }
}