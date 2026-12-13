class Solution {
    public int[] resultArray(int[] nums) {
        int n =nums.length;
        int[] arr1=new int[n];
        int[] arr2=new int[n];
        int[] res=new int[n];
        int j=0;
        int k=1;
        arr1[0] = nums[0];
        arr2[0] = nums[1];
        for(int i=2;i<nums.length;i++){
            if(arr1[k-1]>arr2[j]){
                arr1[k] = nums[i];
                k++;
            }else{
                arr2[j+1] = nums[i];
                j++;
            }
        }
        for(int i=0;i<k;i++){
            res[i] = arr1[i];
        }
        for(int i=0;i<j+1;i++){
            res[k+i] = arr2[i];
        }
        return res;
    }
}