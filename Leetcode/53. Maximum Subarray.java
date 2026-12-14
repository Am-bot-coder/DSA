class Solution {
    public int maxSubArray(int[] nums) {
        int best = nums[0];
        int ans = nums[0];

        int n = nums.length;

        for(int i=1;i<n;i++){
            int temp1 = nums[i];
            int temp2 = best+nums[i];

            if(temp2>temp1){
                best = temp2;
            }
            else{
                best = temp1;
            }

            if(best>ans){
                ans = best;
            }


        }

        return ans;

        
    }
}