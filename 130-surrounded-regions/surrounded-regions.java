class Solution {
    public void solve(char[][] b) {
        int n=b.length;
        int m=b[0].length;
        for(int i=0;i<m;i++){
            if(b[0][i]=='O') help(0,i,b);
            if(b[n-1][i]=='O') help(n-1,i,b);
        }
        for(int i=0;i<n;i++){
            if(b[i][0]=='O') help(i,0,b);
            if(b[i][m-1]=='O') help(i,m-1,b);
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(b[i][j]=='O') b[i][j]='X';
                if(b[i][j]=='k') b[i][j]='O';
            }
        } 

        }
    public void help(int i,int j,char[][] c){
        if(i<0 || j<0 || i>=c.length || j>=c[i].length || c[i][j]!='O') return;
        c[i][j]='k';
        help(i+1,j,c);
         help(i-1,j,c);
          help(i,j+1,c);
           help(i,j-1,c);
    }
}