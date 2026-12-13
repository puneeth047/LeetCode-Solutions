class Solution {
    public String largestOddNumber(String num) {
        String sc = new String();
        int i=num.length()-1;
        while(i>=0){
            if( (num.charAt(i) - '0')%2 != 0 ){
                sc+=num.substring(0,i+1);
                break;
            }
            i--;
        }
        return sc;
    }
}