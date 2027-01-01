class Solution {
    public int maxProduct(int[] nums) {
        int curMax = nums[0];
        int curMin = nums[0];
        int bestRes = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int tempMax = Math.max(nums[i], Math.max(curMax * nums[i], curMin * nums[i]));
            curMin = Math.min(nums[i], Math.min(curMax * nums[i], curMin * nums[i]));
            curMax = tempMax;
            bestRes = Math.max(bestRes, curMax);
        }

        return bestRes;
    }
}