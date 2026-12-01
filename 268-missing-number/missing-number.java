class Solution {
    public int missingNumber(int[] nums) {
        int sum=0;
        int n =nums.length;
        for(int i:nums) sum+=i;
        int res =(n*(n+1))/2;

        return res-sum;
    }
}