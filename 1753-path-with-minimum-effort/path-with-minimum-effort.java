class Solution {
    public int minimumEffortPath(int[][] heights) {
        int n=heights.length;
        int m=heights[0].length;
        DSU dsu = new DSU();
        dsu.set(n*m);
        int[][] dir ={{0,1},{1,0},{0,-1},{-1,0}};
        List<int[]> li = new ArrayList<>();


        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                int u=i*m+j;
                for(int[] d:dir){
                    int r=i+d[0];
                    int c=j+d[1];
                    if(r>=0 && c>=0 && r<n && c<m){
                        int v=r*m+c;
                        int wt = Math.abs(heights[i][j]-heights[r][c]);
                        li.add( new int[]{u,v,wt});
                    }
                }            
            }
        }


        Collections.sort(li,(a,b)->Integer.compare(a[2],b[2]));
        for(int[] arr :li){
            int u=arr[0];
            int v =arr[1];
            int wt =arr[2];
            dsu.union(u,v);
            if(dsu.find(0)==dsu.find(m*n-1)){
                return wt;
            }
        }
          return 0; 
    }
}

class DSU{
    int[] par;
    int[] rank;
    
    public void set(int n){
          par =new int[n];
            rank =new int[n];
        for(int i=0;i<n;i++){
          
            par[i]=i;
            rank[i]=0;
        }
    }

    public int find(int v){
        if(par[v]==v) return v;
        return par[v] = find(par[v]);
    }

    public void union(int v1,int v2){
        int p1=find(v1);
        int p2=find(v2);

        if(p1==p2) return;
        if(rank[p1]==rank[p2]){
            par[p2]=p1;
            rank[p1]++;

        }
        else if(rank[p2]>rank[p1]){
            par[p1]=p2;
            rank[p2]++;
        }
        else{
             par[p2]=p1;
            rank[p1]++;
        }
          
      }
}