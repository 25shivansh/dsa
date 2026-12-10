class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        Map<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int []op:operations){
            int x=op[0];
            int y=op[1];
            int idx=map.get(x);
            nums[idx]=y;
            map.remove(x);
            map.put(y,idx);
        }
        return nums;
    }
}