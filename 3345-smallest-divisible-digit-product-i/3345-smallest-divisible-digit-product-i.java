class Solution {
    public int smallestNumber(int n, int t) {
        int num = n;
        int ans = -1;
        while(t<=10){
            int prod = 1;
            while(num>0){
                int ld = num%10;
                prod = prod * ld;
                num = num/10;
            }
            if(prod%t!=0){
                n++;
                num = n;
            }else{
                ans = n;
                break;
            }
        }
        return ans;
    }
}