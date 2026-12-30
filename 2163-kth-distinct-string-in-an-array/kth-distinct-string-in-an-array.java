class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> mp = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            mp.put(arr[i], mp.getOrDefault(arr[i], 0) + 1);
        }
        int i = 0;
        String ans = "";

        for (String s : arr) {
            if (mp.get(s) == 1)
                i++;
            if (i == k) {
                ans = s;
                break;
            }

        }
        return ans;
    }
}