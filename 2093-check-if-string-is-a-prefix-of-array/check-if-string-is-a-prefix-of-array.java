class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb =new StringBuilder();
        for(String st:words){
            for(int i=0;i<st.length();i++){
                sb.append(st.charAt(i));
            }
            if(s.equals(sb.toString())) return true; 
        }
        return false;
    }
}