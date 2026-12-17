class Solution {
    public int maxSubArray(int[] nums) {
        int maxsum=nums[0];
            int currentsum=0;
        for(int ele:nums)
        {
            currentsum+=ele;
            if(currentsum>maxsum)
            maxsum=currentsum;
            if(currentsum<0)
            currentsum=0;
        }
        return maxsum;
    }
}