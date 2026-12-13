class Solution {
    public String addBinary(String a, String b) {
        int i = a.length()-1;
        int j = b.length()-1;
        
        StringBuilder ans = new StringBuilder();
        int c = 0;
        while( i>=0 || j>=0 || c!=0){
            int sum = c;
            if(i>=0)  sum += a.charAt(i) - '0';
            
            
            if(j>=0) sum += b.charAt(j) - '0';
            
            int x = sum % 2;
            int y = sum / 2;
            
            ans.append(x);
            c = y; 
            
            i--;
            j--;
        }
        return ans.reverse().toString();

    }
}