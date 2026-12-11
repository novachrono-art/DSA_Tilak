class Solution {
    public int longestPalindrome(String[] words) {
        Map<String,Integer> mp =new HashMap<>();
        int len=0;
        for(String w:words){
            String rev=""+w.charAt(1)+w.charAt(0);
            if(mp.getOrDefault(rev,0)>0){
                len+=4;
                mp.put(rev,mp.get(rev)-1);
            }
            else{
                mp.put(w,mp.getOrDefault(w,0)+1);
            }
        }
        for(String w:mp.keySet()){
            if(w.charAt(0)==w.charAt(1) && mp.get(w)>0){
                len+=2;
                break;
            }
        }
        return len;
    }
}