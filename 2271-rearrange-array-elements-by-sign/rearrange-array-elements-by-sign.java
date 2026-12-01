class Solution {
    public int[] rearrangeArray(int[] nums) {
         int eidx=0;
         int odidx=1;
         int[] ans = new int[nums.length];
         for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                ans[eidx]=nums[i];
                eidx+=2;
            }
            else{
                ans[odidx]=nums[i];
                odidx+=2;
            }
         }
         return ans;
    }
}