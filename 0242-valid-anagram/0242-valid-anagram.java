class Solution {
    public boolean isAnagram(String s, String t) {
        s = s.toUpperCase();
        t = t.toUpperCase();
        if(s.length()!=t.length()){
            return false;
        }
        
        int[] freq=new int[26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i) - 'A']++;
        }

        for(int i=0;i<t.length();i++){
            freq[t.charAt(i) - 'A']--;
        }
        for(int i=0;i<26;i++){
            if(freq[i]!=0){
                return false;
            }
        }
        return true;
    }
}