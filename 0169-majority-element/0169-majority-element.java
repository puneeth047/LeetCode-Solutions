class Solution {
    public int majorityElement(int[] nums) {
        int cnt=0;
        int ele=0;
        int n=nums.length;
        // Initially applying MOORE's Voting Algorithm
        for(int i=0;i<n;i++){
            if(cnt==0){
                cnt=1;
                ele=nums[i];
            }else if(nums[i]==ele){
                cnt++;
            }else{
                cnt--;
            }
        }
        // Verification of Element which i got.
        int cnt1=0;
        for(int j=0;j<n;j++){
            if(nums[j]==ele) {
                cnt1++;
            }    
        }
        if(cnt1>(n/2)){
            return ele;
        }
        return -1;

    }
}