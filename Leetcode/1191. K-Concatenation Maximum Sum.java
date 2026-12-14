class Solution {
    public int kConcatenationMaxSum(int[] arr, int k) {

        long res = arr[0];
        long best = arr[0];
        long sum = 0;

        int n = arr.length;

        
        for (int num : arr) {
            sum += num;
        }

        
        for (int i = 1; i < n * Math.min(k, 2); i++) {

            long temp1 = arr[i % n];
            long temp2 = arr[i % n] + best;

            best = Math.max(temp1, temp2);

            res = Math.max(res, best);
        }

        // Add contribution of remaining copies
        if (k > 2 && sum > 0) {
            res += (k - 2L) * sum;
        }

        // Handle empty subarray and modulo
        return (int) (Math.max(0L, res) % 1_000_000_007L);
    }
}