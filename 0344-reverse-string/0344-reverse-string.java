class Solution {
    public void reverseString(char[] s) {
        int i=0,j=s.length-1;
        char temp;
        for(int k=0;k<s.length/2;k++){
            if(i<=j){
                temp = s[i];
                s[i] = s[j];
                s[j] = temp;
            }
            i++; j--;
        }
    }
}