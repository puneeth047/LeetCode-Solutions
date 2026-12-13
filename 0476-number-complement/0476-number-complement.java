class Solution {
    public int findComplement(int num) {

        int n = num;
        int cnt = 0;
        while(num!=0){
            num = num >>1;
            cnt++;
        }
        double x = Math.pow(2,cnt) - 1;

        return n ^(int) x;

    }
}