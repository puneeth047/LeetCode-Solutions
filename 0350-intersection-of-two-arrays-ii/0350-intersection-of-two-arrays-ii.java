class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        
        List<Integer> arr = new ArrayList<>();
        int ni=nums1.length;
        int nj=nums2.length;
        int i=0; int j=0;
        Arrays.sort(nums1);
        Arrays.sort(nums2);
       
        while(i<ni && j<nj){
            if(nums1[i]==nums2[j]){
                arr.add(nums1[i]);
                i++;
                j++;
            }else if(nums1[i]<nums2[j]){
                i++;
            }else{
                j++;
            }
        }
        int[] result = new int[arr.size()];
        for(int k=0;k<arr.size();k++){
            result[k] = arr.get(k);
        }
        return result;
        
    }
}