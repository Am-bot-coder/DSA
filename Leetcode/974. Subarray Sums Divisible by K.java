class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int res = 0;
        int sum=0;
        Map<Integer,Integer> maps = new HashMap<>();
        maps.put(0,1);
        for(int i=0;i<nums.length;i++){
            sum += nums[i];
            int rem = ((sum % k) + k) % k;
            res+=maps.getOrDefault(rem,0);
            maps.put(rem,maps.getOrDefault(rem,0)+1);
        }

        return res;
    }
}