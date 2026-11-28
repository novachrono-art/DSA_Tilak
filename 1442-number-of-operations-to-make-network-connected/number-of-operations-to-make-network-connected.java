class Solution {
    public int makeConnected(int n, int[][] cn) {
        DSU dsu = new DSU();
        dsu.set(n);
        int ct=0;
        int cb=0;
        for(int i[]:cn){
            int u=i[0];
            int v=i[1];
            if(dsu.find(u)!=dsu.find(v)){
                dsu.union(u,v);
                ct++;
            }
            else{
                cb++;
            }
        }
        if(cn.length<n-1) return -1;
        return n-ct-1;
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
        return par[v] =find(par[v]);
    }

    public void union(int v1,int v2){
        int p1 =par[v1];
        int p2 =par[v2];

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