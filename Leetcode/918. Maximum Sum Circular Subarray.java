class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int res1 = nums[0];
        int res2 = nums[0];
        int best1 = nums[0];
        int best2 = nums[0];

        int sum = Arrays.stream(nums).sum();

        int n = nums.length;

        for(int i=1 ;i<n;i++){            

            int temp1 = nums[i];
            int temp2 = nums[i] + best1;
            int temp3 = nums[i] + best2;

            best1 = Math.max(temp1,temp2);
            best2 = Math.min(temp1,temp3);

            res1 = Math.max(res1,best1);
            res2 = Math.min(res2,best2);
        }
        if(res1<0){
            return res1;
        }
        return Math.max(res1,sum-res2);
        
    }
}