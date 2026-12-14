class Solution {
    public int maxProduct(int[] nums) {
        long res = nums[0];
        long best1 = nums[0];
        long best2 = nums[0];

        int n = nums.length;

        for(int i =1;i<n;i++){
            long temp1 = nums[i];
            long temp2 = nums[i]*best1;
            long temp3 = nums[i]*best2;         

            best1 = Math.max(temp1,Math.max(temp2,temp3));
            best2 = Math.min(temp1,Math.min(temp2,temp3));           
            
            res = Math.max(res,Math.max(best1,best2));
        }

        return (int)res;
    }
}