class Solution {
    public long maxProduct(int[] nums) {
        long maxi = 0, smaxi = 0;
        for(int i : nums){
            if(Math.abs(i)>=maxi){
                smaxi=maxi;
                maxi=Math.abs(i);
            }
            else if(Math.abs(i)>smaxi) smaxi=Math.abs(i);
        }
        return maxi*smaxi*100000;
    }
}