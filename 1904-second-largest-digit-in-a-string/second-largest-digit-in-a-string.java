class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> li =new TreeSet<>();
        for(int i=0;i<s.length();i++){
            char c =s.charAt(i);
            if(Character.isDigit(c)){
                li.add(c-'0');
            }
        }
        if(li.size()<2) return-1;
        li.pollLast();
        return li.last();
    }
}