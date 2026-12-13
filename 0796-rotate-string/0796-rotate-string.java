class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length()) return false;

        String ans = new String();
        for(int i=0;i<s.length();i++){
            ans = s.substring(i) + s.substring(0,i);
            if(ans.equals(goal)) return true;
        }
        return false;
    }
}