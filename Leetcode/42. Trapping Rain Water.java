class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int left = 0;
        int right = n-1; 
        int res = 0;
        int level = 1;
        while(left<right){
            if(height[left]<level){
                left++;
            }
            else if(height[right]<level){
                right--;
            }
            else{
                int temp = right-left+1;
                int ptr = left;
                while(ptr<=right){
                    if(height[ptr]>=level){
                        temp--;
                    }
                    ptr++;
                }
                res+=temp;
                level++;
            }
            
        }
        return res;
    }
}





class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length - 1;

        int leftMax = 0;
        int rightMax = 0;
        int res = 0;

        while (left < right) {

            if (height[left] <= height[right]) {

                leftMax = Math.max(leftMax, height[left]);

                res += leftMax - height[left];

                left++;
            }
            else {

                rightMax = Math.max(rightMax, height[right]);

                res += rightMax - height[right];

                right--;
            }
        }

        return res;
    }
}