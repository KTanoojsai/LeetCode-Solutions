class Solution {
    public int maxSubArray(int[] nums) {
        int left=0;
        int sum=nums[0];
        int right=0;
        int bestSum=nums[0];
        for( right=1 ; right<nums.length;right++)
        {
            sum=Math.max(nums[right],sum + nums[right]);
            bestSum=Math.max(sum,bestSum);
        }
        return bestSum;
    }
}