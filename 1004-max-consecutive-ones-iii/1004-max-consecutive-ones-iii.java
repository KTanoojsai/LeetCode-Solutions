class Solution {
    public int longestOnes(int[] nums, int k) {
        int left=0,right=0,zeroCount=0,count=0,maxCount=0;
        for(right=0; right< nums.length;right++)
        {
            int readEle=nums[right];
            if(readEle==0)
                zeroCount++;
            while(zeroCount>k)
            {
                if(nums[left]==0)
                    zeroCount--;
                left++;
            }
            count=right-left +1;
            maxCount=Math.max(count,maxCount);

        }
        return maxCount;
    }
}