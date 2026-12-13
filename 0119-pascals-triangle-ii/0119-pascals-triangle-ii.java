class Solution {
    public List<Integer> getRow(int rowIndex) {
        long res=1;
        List<Integer> ans = new ArrayList<>();
        ans.add(1);
        if(rowIndex==0) return ans;
        for(int i=0;i<rowIndex;i++){
            res = res * (long) (rowIndex-i);
            res = res / (long) (i+1);
            ans.add((int) res);
        }
        return ans;
    }
}