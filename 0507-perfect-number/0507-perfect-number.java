class Solution {
    public boolean checkPerfectNumber(int num) {
        int sum=0,a=num;if(num<=1) return false;
        for(int i=1;i<=Math.sqrt(num);i++){
            if( a % i == 0){
                sum+= i;

                if(i!=a/i && a!=a/i){
                    sum+=a/i;
                }
            }
        }
        if(sum==a) return true;
        return false;
    }
}