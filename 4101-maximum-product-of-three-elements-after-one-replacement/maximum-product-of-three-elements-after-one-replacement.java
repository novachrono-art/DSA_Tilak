class Solution {
    public long maxProduct(int[] nums) {
        long lar=0;
        long slar=0;
        for(int i=0;i<nums.length;i++){
            long val =(long)Math.abs(nums[i]);
            if(val>lar){
                slar=lar;
                lar=val;
            }
            else if(val>slar){
               slar =val;
            }
        }
        return lar*slar*100000L;
    }
}