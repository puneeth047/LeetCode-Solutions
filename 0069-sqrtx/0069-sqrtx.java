class Solution {
    public int mySqrt(int x) {
        int low = 1;
        int high = x/2;
        if(x==1) return 1;
        while(low<=high){
            long mid = (low+high)/2;
            if((mid*mid)<=x){
                low = (int)mid+1;
            }else{
                high = (int)mid-1;
            }
        }
        return high;
    }
}