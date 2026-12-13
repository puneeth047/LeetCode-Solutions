import java.util.*;
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
     int low=1; int high=Arrays.stream(piles).max().getAsInt(); int ans=Integer.MAX_VALUE;
     while(low<=high){
        int mid=(low+high)/2;
        int totalhrs=func(piles,mid);
        if(totalhrs<=h){
            ans=mid;
            high=mid-1;
        }else{
            low=mid+1;
        }
     }
     return ans;   
    }
    public int  func(int[] arr,int num){
        int totalhr=0;
        for(int i=0;i<arr.length;i++){
            totalhr+=Math.ceil((double)arr[i]/(double)num);
        }
        return totalhr;
    }
}