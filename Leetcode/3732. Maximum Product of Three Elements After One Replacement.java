class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        int left = 0;
        int right = n-1;

        long arr[] = new long[3];
        
        long mul = 1;

        for(int i=0;i<2;i++){
            if(Math.abs(nums[left])>Math.abs(nums[right])){
                arr[i] = nums[left];
                left++;
            }
            else{
                arr[i] = nums[right];
                right--;
            }
            
            mul*=arr[i];
            
        }

        if(Math.abs(mul)==mul){
            return mul * (long)Math.pow(10,5);
        }
        else{
            return mul * (long)Math.pow(10,4)* -10;
        }

    }
}