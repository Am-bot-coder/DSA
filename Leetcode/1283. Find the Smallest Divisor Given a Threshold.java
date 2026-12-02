class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int n = nums.length;
        long left = 1;
        long right = 0;

        long res = right;
        for(int i=0;i<n;i++){
            if(nums[i]>right){
                right = nums[i];
            }
        }
        while(left<=right){
            
            long mid = (right + left)/2;
            long h =0;
            for(int i =0;i<n;i++){
                int temp = nums[i];
                if(temp%mid==0){
                    h += temp/mid;
                }
                else{
                    h += (temp/mid)+1;
                }

            }
            if(h<=threshold){
                res = mid;
                right = mid-1;
            }
            else{
                left = mid+1;
            }
        }

        return (int)res;

        
    }
}