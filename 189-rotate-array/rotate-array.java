class Solution {
    public void rotate(int[] nums, int k) {
        if(nums.length==0 || k==0) return;
        int n=nums.length;
        k=k%n;
        help(0,nums.length-1,nums);
        help(0,k-1,nums);
        help(k,nums.length-1,nums);
    }
    public void help(int i,int j,int[] arr){
        while(i<j){
            int tmp =arr[i];
            arr[i]=arr[j];
            arr[j]=tmp;
            i++;j--;
        }
    }
}