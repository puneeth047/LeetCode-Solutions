class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> result=new ArrayList<>();
      for(int i=0;i<=nums.length-1;i++){
        int num=nums[i];
        num=Math.abs(num);
        if(nums[num-1]>0){
        nums[num-1] = nums[num-1] * (-1);
        }
      }

      for(int j=0;j<nums.length;j++){
        if(nums[j]>0){
            result.add(j+1);
        }
      }
      return result;
    }
}