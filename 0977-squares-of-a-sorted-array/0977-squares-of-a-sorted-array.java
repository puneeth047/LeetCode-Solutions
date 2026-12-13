class Solution {
    public int[] sortedSquares(int[] nums) {

        int ans[] = new int[nums.length];
        int i=0;
        int j=nums.length-1;
        int k=nums.length-1;
        while(i<=j){
            int var1 = nums[i]*nums[i];
            int var2 = nums[j]*nums[j];
            if(var1>var2){
                ans[k] = var1;
                k--;
                i++;
            }else{
                ans[k] = var2;
                k--;
                j--;
            }
          
                
        }
        
        return ans;
        
    }
}
        
    