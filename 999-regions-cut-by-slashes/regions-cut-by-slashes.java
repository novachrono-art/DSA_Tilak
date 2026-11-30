class Solution {
    public int regionsBySlashes(String[] grid) {
        int n=grid.length;
        int m=3*n;

        int[][] arr = new int[m][m];
        int[][] dir ={{0,1},{1,0},{0,-1},{-1,0}};
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                int r = i*3;
                int c =j*3;
                
                char ch = grid[i].charAt(j);
                if(ch=='/'){
                    arr[r][c+2]=1;
                    arr[r+1][c+1]=1;
                    arr[r+2][c]=1;
                }
                else if(ch=='\\'){
                    arr[r][c]=1;
                    arr[r+1][c+1]=1;
                    arr[r+2][c+2]=1;
                }
            }
        }

        DSU dsu  = new DSU();
        dsu.set(m*m);
        for(int i=0;i<m;i++){
            for(int j=0;j<m;j++){
                if(arr[i][j]==1) continue;

                int u = i*m+j;

                for(int[] d:dir){
                    int x = i+d[0];
                    int y= j+d[1];

                    if(x>=0 && y>=0 && x<m && y<m && arr[x][y]==0){
                        int v =x*m+y;
                        dsu.union(u,v);
                    }
                }
            }
        }
        int ans=0;
        for(int i=0;i<m*m;i++){
            if(arr[i/m][i%m]==0 && dsu.find(i)==i) ans++;
        }
        return ans;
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

    public void union(int v1, int v2){
        int p1 =find(v1);
        int p2 = find(v2);

        if(p1==p2) return;
        
        if(rank[p1]==rank[p2]){
            par[p2]=p1;
            rank[p1]++;
        }
        else if(rank[p1]>rank[p2]){
              par[p2]=p1;
            rank[p1]++;
        }
        else{
            par[p1]=p2;
            rank[p2]++;
        }
        
     }

}