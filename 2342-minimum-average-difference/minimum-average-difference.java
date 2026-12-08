class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        // Total Sum
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
        }

        long LS = 0;
        long RS = 0;

        int result = Integer.MAX_VALUE;
        int idx = -1;

        for (int i = 0; i < n; i++) {
            LS += nums[i];
            RS = sum - LS;

            int n1 = i + 1;
            int n2 = n - n1;

            long leftAvg = LS / n1;
            long rightAvg = (i == n - 1) ? 0 : RS / n2;

            int diff = (int) Math.abs(leftAvg - rightAvg);

            if (result > diff) {
                result = diff;
                idx = i;
            }
        }
        return idx;
    }
}