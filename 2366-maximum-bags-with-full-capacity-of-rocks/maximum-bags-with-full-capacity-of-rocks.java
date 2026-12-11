class Solution {
    public int maximumBags(int[] capacity, int[] rocks, int additionalRocks) {
        int[] res =new int[rocks.length];
        for(int i=0;i<rocks.length;i++){
            res[i]=capacity[i]-rocks[i];
        }
       Arrays.sort(res);
       int ct=0;
       for(int i:res){
         if(i<=additionalRocks){
            additionalRocks-=i;
            ct++;
         }
         else{
            break;
         }
       }
        return ct;
    }
}