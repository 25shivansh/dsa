class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m =s.length();
        int n=sub.length();
        Map<Character,Set<Character>>map=new HashMap<>();
        // store the mappings in the Hashmap
        for(char[]mapping:mappings){
            char from=mapping[0];
            char to=mapping[1];
            map.computeIfAbsent(from,k->new HashSet<>()).add(to);
       }
       for(int i=0;i<=m-n;i++){
        boolean found=true;
        for(int j=0;j<n;j++){
            char c1=s.charAt(i+j);
            char c2=sub.charAt(j);
            if(c1 != c2 &&
                    !map.getOrDefault(c2, Collections.emptySet()).contains(c1)){
                found=false;
                break;
            }
        }
        if(found){
            return true ;
        }
       }
       return false;

    }
}