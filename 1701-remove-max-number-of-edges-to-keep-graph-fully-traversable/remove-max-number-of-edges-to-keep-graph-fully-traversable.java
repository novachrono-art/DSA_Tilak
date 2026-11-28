class Solution {
    public int maxNumEdgesToRemove(int n, int[][] edges) {
        DSU alice =new DSU();
        DSU bob = new DSU();
        bob.set(n);
        alice.set(n);
 
        int ans=0;

        for(int[] a:edges){
            if(a[0]==3){
                boolean al = alice.union(a[1],a[2]);
                boolean bb= bob.union(a[1],a[2]);

                if(al || bb) ans++;
            }
        }

        for(int[] a:edges){
            if(a[0]==1){
                if(alice.union(a[1],a[2])){
                    ans++;
                }
            }
            else if(a[0]==2){
                if(bob.union(a[1],a[2])) ans++;
            }
        }
        if(alice.comp==1 && bob.comp==1) return edges.length-ans;
        return -1;
    }
}
class DSU{
    int[] par;
    int[] rank;
    int comp;

    public void set(int n){
        par= new int[n+1];
        rank= new int[n+1];
        comp =n;
        for(int i=1;i<=n;i++){
            par[i]=i;
            rank[i]=0;
        }

    }

    public int find(int v){
        if(par[v]==v) return v;
        return par[v] = find(par[v]);
    }

    public boolean union(int v1,int v2){
        int p1 = find(v1);
        int p2 =find(v2);
        
        if(p1==p2) return false;
        if(rank[p1]>rank[p2]){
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
        comp--;
        return true;
    }
}