class Solution {
    public int findPeakElement(int[] nums) {
        int n = nums.length;
        int low = 1;
        int high = n-2;
        if(n==1) return 0;
        if(nums[0]> nums[1]) return 0;
        if(nums[n-2]<nums[n-1]) return n-1;
        while(low<=high){
            int mid = (low + high)/2;
            if(CheckPE(nums,mid)){
                return mid;
                
            }else if(nums[mid-1]<nums[mid]){
                low = mid + 1;
            }else{
                high = mid - 1;
            }    
        }
        return -1;
    }
    public boolean CheckPE(int[] arr,int k){
        if(arr[k-1]<arr[k] && arr[k]>arr[k+1]){
            return true;
        }
        return false;
    }
}