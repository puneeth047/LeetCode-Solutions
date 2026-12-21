class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder ans = new StringBuilder();
        Arrays.sort(strs);
        if(strs.length==1){
            return strs[0];
        }
        
        String s1 = strs[0];
        String s2 = strs[strs.length-1];
        
        int m = s1.length();
        int n = s2.length();
        
        
        
        for(int i =0 ;i< Math.min(m,n);i++ ){
            
            if(s1.charAt(i)!=s2.charAt(i)){
                return ans.toString();
            }
            
            ans.append(s1.charAt(i));
            
        }
        return ans.toString();
    }
}