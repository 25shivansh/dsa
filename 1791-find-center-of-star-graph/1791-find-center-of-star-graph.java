class Solution {
    public int findCenter(int[][] edges) {
        // int n=edges.length;
        // List<List<Integer>>adj=new ArrayList<>();
        // for(int i=0i<n;i++){
        //     adj.add(new ArrayList<>());
        // }
        // for(int []e:edges){
        //     int u=e[0];
        //     int v=e[1];
        //     adj.get(u).add(v);
        //     adj.get(v).add(u);
        // }
        Map<Integer,Integer>map=new HashMap<>();
        for(int []e:edges){
            int u=e[0];
            int v=e[1];
            map.put(u,map.getOrDefault(u,0)+1);
            map.put(v,map.getOrDefault(v,0)+1);
        }
        for(Map.Entry<Integer,Integer>entry:map.entrySet()){
            if(entry.getValue()==edges.length){
                return entry.getKey();
            }
        }
        return -1;
    }
}