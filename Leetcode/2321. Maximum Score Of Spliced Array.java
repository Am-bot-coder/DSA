class Solution {
    public int maximumsSplicedArray(int[] nums1, int[] nums2) {
        int sum1 = 0;
        int sum2 = 0;

        int n = nums1.length;
        int diff[] = new int[n];
        for(int i=0;i<n;i++){
            sum1+=nums1[i];
            sum2+=nums2[i];

            diff[i] = nums1[i] - nums2[i];            
        }

        int best1 = diff[0];
        int res1 = diff[0];

        int best2 = diff[0]*-1;
        int res2 = diff[0]*-1;

        for(int i=1;i<n;i++){
            int temp1 = diff[i];
            int temp2 = best1 + diff[i];

            int temp3 = diff[i]*-1;
            int temp4 = diff[i]*-1 + best2;


            best1 = Math.max(temp1,temp2);
            best2 = Math.max(temp3,temp4);

            res1 = Math.max(res1,best1);
            res2 = Math.max(res2,best2);
        }

        return Math.max(sum1+res2,sum2+res1);
    }
}