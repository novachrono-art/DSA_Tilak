class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr =new int[101];
        for(int i=0;i<bulbs.size();i++){
            arr[bulbs.get(i)]++;
        }
        List<Integer> li =new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2!=0) li.add(i);
        }
        return li;
    }
}