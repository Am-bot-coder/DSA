class Solution {
    public int poorPigs(int buckets, int minutesToDie, int minutesToTest) {
        
        int trial = minutesToTest/minutesToDie;
        if(buckets==1){
            return 0;
        }
        int pig = 1;
        while(Math.pow(trial+1,pig)<buckets){
            pig++;
        }

        return pig;
    }
}