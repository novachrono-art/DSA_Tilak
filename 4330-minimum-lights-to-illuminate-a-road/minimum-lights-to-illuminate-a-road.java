class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] diff =new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int l =Math.max(0,i-lights[i]);
                int r=Math.min(n-1,i+lights[i]);
                diff[l]+=1;
                diff[r+1]-=1;
            }
        }
        boolean[] ans = new boolean[n];
        int cur=0;
        for(int i=0;i<n;i++){
           cur+=diff[i];
           ans[i]=cur>0;
        }
        int i=0;
        int res=0;
        while(i<n){
           if(ans[i]) i+=1;
           else{
            res++;
            i+=3;
           }
        }
        return res;
    }
}