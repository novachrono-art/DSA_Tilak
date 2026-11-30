class Solution {
    public boolean[] distanceLimitedPathsExist(int n, int[][] edgeList, int[][] queries) {
        
        int qlen = queries.length;
        boolean[] ans = new boolean[qlen];

        int[][] qry = new int[qlen][4];
        for(int i=0;i<qlen;i++){
            qry[i][0] = queries[i][0];
             qry[i][1] = queries[i][1];
              qry[i][2] = queries[i][2];
               qry[i][3] = i;
        }
        Arrays.sort(edgeList,(a,b)-> Integer.compare(a[2],b[2]));

        Arrays.sort(qry,(a,b)-> Integer.compare(a[2],b[2]));

        DSU dsu = new DSU();
        dsu.set(n);
        int m = edgeList.length;
        int idx=0;
        for(int i=0;i<qlen;i++){
              int p= qry[i][0];
              int q= qry[i][1];
              int lim= qry[i][2];
              int ogidx= qry[i][3];

              while(idx<m && edgeList[idx][2]<lim){
                   dsu.union(edgeList[idx][0],edgeList[idx][1]);
                   idx++;
              }

              ans[ogidx] = dsu.find(p) == dsu.find(q);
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

    public boolean union(int v1, int v2){
        int p1 =find(v1);
        int p2 = find(v2);

        if(p1==p2) return false;
        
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
        return true;
     }

}