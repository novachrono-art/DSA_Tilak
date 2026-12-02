class Solution {
    public int reversePairs(int[] nums) {
        return sort(0,nums.length-1,nums);
    }

    public int sort(int i,int j,int arr[]){
        if(i>=j) return 0;
        int ct=0;
        int mid=i+(j-i)/2;

        ct+= sort(i,mid,arr);
        ct+= sort(mid+1,j,arr);

        ct+= pair(arr,i,mid,j);
        merge(arr,i,mid,j);
        return ct;
    }

    public int pair(int[] arr,int i,int mid,int j){
        int ct=0;
        int right=mid+1;
        for(int left=i;left<=mid;left++){
            while(right<=j && (long)arr[left] > 2L*(long)arr[right]){
                right++;
            }
            ct+=right-mid-1;
        }
        return ct;
    }

    public void merge(int[] arr,int left,int mid,int ri){
        int[] tmp =new int[ri-left+1];
        int i=left;
        int j=mid+1;
        int k=0;
        while(i<=mid && j<=ri){
            if(arr[i]<=arr[j]){
                tmp[k]=arr[i];
                i++;
            }
            else{
                tmp[k]=arr[j];
                j++;
            }
            k++;
        }
        while(i<=mid){
            tmp[k]=arr[i];
            i++;
            k++;
        }
        while(j<=ri){
            tmp[k]=arr[j];
            j++;
            k++;
        }

        for(int x=0;x<tmp.length;x++){
            arr[left+x]=tmp[x];
        }
    }
        
}