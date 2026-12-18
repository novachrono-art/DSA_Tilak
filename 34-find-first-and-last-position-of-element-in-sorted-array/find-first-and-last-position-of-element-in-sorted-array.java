class Solution {
    public int[] searchRange(int[] nums, int target) {
        int fst=-1;
        int lst=-1;
        int i=0;
        int j=nums.length-1;
        while(i<=j){
            int mid=i +(j-i)/2;
            if(nums[mid]==target){
                fst=mid;
                j=mid-1;
            }
            else if(nums[mid]>target){
                  j=mid-1;
            }
            else{
                i=mid+1;
            }
        }
        i=0;
        j=nums.length-1;
         while(i<=j){
            int mid=i +(j-i)/2;
            if(nums[mid]==target){
                lst=mid;
                i=mid+1;
            }
            else if(nums[mid]>target){
                  j=mid-1;
            }
            else{
                i=mid+1;
            }
        }
        return new int[]{fst,lst};
    }
}