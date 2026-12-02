class Solution {
    public boolean[] friendRequests(int n, int[][] rest, int[][] requests) {
        boolean[] res=new boolean[requests.length];
        Dsu d = new Dsu();
        d.set(n);
        for(int i=0;i<requests.length;i++){
            int u=requests[i][0];
            int v=requests[i][1];
            
            int pu =d.find(u);
            int pv=d.find(v);
            if(pu==pv){
                res[i]=true;
                continue;
            }
             boolean k=false;
            for(int j=0;j<rest.length;j++){
                int a = rest[j][0];
                int b=rest[j][1];

                int pa=d.find(a);
                int pb=d.find(b);

                if(pa==pu && pb==pv || pa==pv && pb==pu){
                    k=true;
                    break;
                }
            }
            if(k==false){
                res[i]=true;
                d.union(u,v);
            }
            else{
               res[i]=false;
            }
        }
        return res;

    }
}
class Dsu{
    int[] par;
    int[] rank;

    public void set(int n){
        par = new int[n+1];
        rank = new int[n+1];
        for(int i=0;i<=n;i++){
            par[i]=i;
            rank[i]=0;
        }
    }

    public int find(int e){
        if(par[e]==e) return e;
        par[e]=find(par[e]);
        return par[e];
    }

    public void union(int n1,int n2){
        int p1 =find(n1);
        int p2 =find(n2);

        if(p1==p2){
            return;
        }
        if(rank[p1]==rank[p2]){
            par[p2]=p1;
            rank[p1]++;
        }
        else if(rank[p1]>rank[p2]){
            par[p2]=p1;
        }
        else{
            par[p1]=p2;
        }
    }
}