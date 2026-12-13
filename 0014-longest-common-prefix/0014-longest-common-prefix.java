class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length;
        if(n==1) return strs[0];
        Arrays.sort(strs);
        String s = new String();
        String f = strs[0];
        String l = strs[n-1];
        int i=0;

        while(i<=f.length()-1 && i<=l.length()-1){
            if(f.charAt(i) != l.charAt(i)){
                break;
            }else{
                s+=f.charAt(i);
                i++;
            }
            
        }
        return s;
    }
}