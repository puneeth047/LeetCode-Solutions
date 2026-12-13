class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int ls=0;
        int rs=0;
        int max =0;

        for(int i=0;i<=k-1;i++) ls = ls+cardPoints[i];
        max = ls;
        int rind=cardPoints.length-1;

        for(int i=k-1;i>=0;i--){
            ls = ls-cardPoints[i];
            rs=rs+cardPoints[rind];
            rind = rind -1;
            max = Math.max(max,ls+rs);
        }
        return max;
    }
}