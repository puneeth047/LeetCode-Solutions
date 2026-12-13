class Solution {
    public boolean isUgly(int n) {
        if(n<=0) return false;
        for(int fact=2;fact<=5;fact++){
            if(fact==4) continue;
            while(n%fact==0){
                n/=fact;
            }
        }
        return n==1;
        
    }
}