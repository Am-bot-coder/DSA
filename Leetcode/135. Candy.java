class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int temp[] = new int[n];
        Arrays.fill(temp,0);
        

        for(int i=0;i<n;i++){
            if(i>0 && ratings[i]>ratings[i-1]){
                temp[i] = temp[i-1]+1;
            }
            else{
                temp[i]++;
            }
        }
        for(int i=n-1;i>=0;i--){
            if(i<n-1 && ratings[i]>ratings[i+1]){
                if(i>0 && ratings[i-1]<ratings[i] && temp[i]>temp[i+1]){
                    continue;
                }
                temp[i]=temp[i+1]+1;
            }
        }

        int candies = 0;
        for(int x:temp){
            candies+=x;
        }
        return candies;
    }
}