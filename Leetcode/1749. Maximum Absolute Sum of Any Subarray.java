class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int res = Math.abs(nums[0]);
        int best1 = nums[0];
        int best2 = nums[0];
        int n = nums.length;

        for(int i=1;i<n;i++){
            int temp1 = nums[i];
            int temp2 = nums[i]+best1;
            int temp3 = nums[i]+best2;

            best1 = Math.max(temp1,temp2);
            best2 = Math.min(temp1,temp3);

            res = Math.max(res,Math.max(best1,Math.abs(best2)));            
        }

        return Math.abs(res);
    }
}