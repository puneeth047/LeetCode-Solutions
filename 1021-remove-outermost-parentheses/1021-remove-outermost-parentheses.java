class Solution {
    public String removeOuterParentheses(String s) {
        int cnt=0;
        String sc = new String();
        for(char c : s.toCharArray()){
            if(c == '('){
                if(cnt<=0) {
                    cnt++;
                    continue;
                }
                cnt++;
                sc+='(';
            }else if(c == ')'){
                cnt--;
                if(cnt<=0) continue;
                sc+=')';
            }
        }
        return sc;
    }
}