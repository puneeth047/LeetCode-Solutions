class Solution {
    public int[] twoSum(int[] numbers, int target) {
        return tS(numbers,target);
    }
    public int[] tS(int[] arr, int target) {
        // code here
        int i=0;
        int sum=0;
        int j = arr.length-1;
            
        while ( i <= j ){
            
            sum = arr[i] + arr[j];
            
            if (sum==target){
                return new int[] {i+1,j+1};
            }
            
            else if (sum>target){
                j--;
            }
            
            else {
                i++;
            }
            
            
        }
        return new int[] {-1,-1};
    }
}