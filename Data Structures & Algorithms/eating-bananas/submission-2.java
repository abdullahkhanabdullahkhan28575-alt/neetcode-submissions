public class Solution {
    static boolean isvalid(int piles[],int h, int k){
        long hours=0;
        for (int i=0; i<piles.length; i++){
            hours+=(piles[i]+k-1)/k;
            if(hours>h){
                return false;

            }
        }
        return true;
     
    }
    public int minEatingSpeed(int[] piles, int h) {
       int max =0;
       for(int i=0; i<piles.length; i++){
        max=Math.max(max ,piles[i]);
       }
       int s=1;
       int e=max;
       int ans=max;
       while(s<=e){
        int mid=s+(e-s)/2;
        if(isvalid(piles,h,mid)){
            ans=mid;
            e=mid-1;

        }
        else{
            s=mid+1;
        }

       }
       return ans;
    }
}