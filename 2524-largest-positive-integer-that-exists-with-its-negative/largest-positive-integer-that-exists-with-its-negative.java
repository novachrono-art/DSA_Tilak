class Solution {
    public int findMaxK(int[] nums) {
        int ans=-1;
        for(int i=0;i<nums.length;i++){
            int val=nums[i];
            if(val>0){
                for(int j=0;j<nums.length;j++){
                    if(nums[j]==(-val)){
                        ans=Math.max(ans,val);
                    }
                }
            }
        }
        return ans;
    }
}