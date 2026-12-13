class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int presum = 0;
        int cnt = 0;
        map.put(0,1);
        for(int i=0;i<nums.length;i++){
            presum += nums[i];
            int required = presum - k;
            
            if(map.containsKey(required)){
                cnt += map.get(required);
            }
            map.put(presum,map.getOrDefault(presum,0)+1);
            
        }
        return cnt;
    }
}