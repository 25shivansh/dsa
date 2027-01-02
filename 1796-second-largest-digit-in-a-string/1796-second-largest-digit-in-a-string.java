class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer>ts=new TreeSet<>();
        for(char ch:s.toCharArray()){
            if(ch>='0' && ch<='9'){
                ts.add(ch-'0');
            }
        }
        if(ts.size()<2)return -1;
        else return ts.lower(ts.last()); 
    }
}