class Solution {
    public int fib(int n) {
        int n1=1,n2=1;
        int count=3,a=0;
        if(n==0){
            return 0;
        }else if(n==1){
            return n1;
        }else if(n==2){
            return n2;
        }else{
            while(count<=n){
                a=n1+n2;
                n1=n2;
                n2=a;
                count++;
            }
        }
        return a;
    }
}