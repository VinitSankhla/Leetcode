class Solution {
    public int mySqrt(long x) {
        if(x==0) return 0;
        long low = 1, high = x;
        while(low<=high){
            long mid = low + (high - low) / 2;
            if(mid == x / mid) return (int) mid;
            else if(mid < x / mid) low = mid + 1;
            else high = mid - 1;
        }
        return (int) high;
    }
    public int arrangeCoins(int n) {
        long m = (long) n;
        return (mySqrt(1+8*m) - 1) / 2;
    }
}