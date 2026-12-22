class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int size =map.size();
        if(size==k)return 0;
        int count =0;
        while(map.size()>k){
           char minChar=' ';
           int minFreq=Integer.MAX_VALUE;
           for(char ch:map.keySet()){
            if(map.get(ch)<minFreq){
                minFreq=map.get(ch);
                minChar=ch;
            }
           }
           count+=minFreq;
           map.remove(minChar); 

        }
        return count ;
    }
}