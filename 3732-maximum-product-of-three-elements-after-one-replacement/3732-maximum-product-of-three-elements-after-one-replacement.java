class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        int []ans=new int [n];
       for(int i=0;i<nums.length;i++){
           if(nums[i]<0){
               ans [i]=-nums[i];
           }else{
            ans[i]=nums[i];
           }
       }
       Arrays.sort(ans);
        int largest=ans[n-1];
        int secondlargest=ans[n-2];
        long result=(long)largest*secondlargest*100000;
        return result;
    }
}