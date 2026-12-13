class Solution {
    public int missingMultiple(int[] nums, int k) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int ans=-1;
        for(int j=1;j<=nums.length+1;j++){
            if(!set.contains(k*j)){
                ans =  k*j;
                break;
            }
        }
        return ans;
    }
}