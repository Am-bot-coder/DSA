class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int left = 0;
        int n = people.length;
        int right = n-1;

        int res=0;

        while(left<=right){
            if(people[left]+people[right]>limit){
                right--;
                res++;
            }
            else{
                right--;
                left++;
                res++;
            }
        }

        return res;
    }
}