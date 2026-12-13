class Solution {
    public int lengthOfLastWord(String s) {
        int n = s.length()-1,cnt=0;
        if(s.length()==1) return 1;

        while(s.charAt(n) == ' ' || !(s.charAt(n) == ' ')){
            
            if(cnt!=0 && s.charAt(n)==' ') break;

            if(s.charAt(n)!=' ') cnt++;

            n--;
            if(n<0) break;
        }
        return cnt;
    }
}