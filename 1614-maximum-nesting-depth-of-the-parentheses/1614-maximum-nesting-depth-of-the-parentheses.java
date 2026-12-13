class Solution {
    public int maxDepth(String s) {
        int max = Integer.MIN_VALUE;
        int cnt=0;
        
        for( char ch : s.toCharArray() ){
            
            if( ch == '(' ){
                cnt++;
            }else if( ch == ')' ){
                cnt--;
            }

            max = Math.max(max,cnt);

        }

        return max;
    }
}