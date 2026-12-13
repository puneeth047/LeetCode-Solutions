class Solution {
    public int maxProduct(int[] nums) {
        int max=Integer.MIN_VALUE;
        int prev=1,suff=1;
        for(int i=0;i<nums.length;i++){
            if(prev==0) prev=1;
            if(suff==0) suff=1;
           prev = prev *nums[i];
           suff = suff *nums[nums.length-i-1];
            max = Math.max(Math.max(prev,suff),max);
        }
        return max;
    }
}