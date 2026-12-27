class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb =new StringBuilder();
        for(int i=0;i<n;i+=2){
        char c =s.charAt(i);
          sb.append(c);
          if(i+1<n){
        int ch =s.charAt(i+1)-'0';
        sb.append((char)(c+ch));
        }
        }
        return sb.toString();
    }
}