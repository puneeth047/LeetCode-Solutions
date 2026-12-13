class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int c = requests.length;
        if(c==1) return requests[0];
        int cnt=requests[0];
        for(int i=0;i<c-1;i++){
            int j = i+1;
            if(requests[i]>requests[j]){
                cnt += (requests[i]-requests[j]);
            }else{
                cnt += (requests[j]-requests[i]);
            }
        }
        return cnt;
    }
}