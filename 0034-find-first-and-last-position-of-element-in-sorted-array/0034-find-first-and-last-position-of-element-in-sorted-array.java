class Solution {
    public int[] searchRange(int[] nums, int target) {
        int lb = lowerbound(nums,target);
        int ub = upperbound(nums,target);
        
        if(lb==nums.length || nums[lb]!=target){
            return new int[] {-1,-1};
        }
        return new int[] {lb,(ub-1)};
    }
    public int lowerbound(int[] arr, int x){
        int ans = arr.length;
        int l = 0;
        int h = arr.length-1;
        while(l<=h){
            int m = (l+h)/2;
            if(arr[m]>=x){
                ans = m;
                h = m - 1;
            }else{
                l = m + 1;
            }
        }
        return ans;
    }

    public int upperbound(int[] arr, int x){
        int ans = arr.length;
        int l = 0;
        int h = arr.length-1;
        while(l<=h){
            int m = (l+h)/2;
            if(arr[m]>x){
                ans = m;
                h = m - 1;
            }else{
                l = m + 1;
            }
        }
        return ans;
    }
}