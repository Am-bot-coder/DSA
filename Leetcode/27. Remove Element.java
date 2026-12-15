class Solution {
    public int removeElement(int[] nums, int val) {
        int change = 0;
        int left = 0;
        int n = nums.length;
        int right = n-1;

        while(left<=right){
            if(nums[right]==val){
                right--;
            }
            else if(nums[left]==val){
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                
                 
            }
            else{
                left++;
                change++;
            }
        }
        return change;

    }
}