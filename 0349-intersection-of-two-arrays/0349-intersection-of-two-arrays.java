class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        
        List<Integer> ans = new ArrayList<>();
        HashSet<Integer> set1 = new HashSet<>();
        
       
        for( int a : nums2){
            set1.add(a);
        }

        for( int b: nums1){
            if(set1.contains(b)){
                ans.add(b);
                set1.remove(b);
            }
        }

       

        int arr[] = new int[ans.size()];
        int k = 0;
        for ( Integer val : ans){
            arr[k++] = val;
        }
        return arr; 
        

    }
}