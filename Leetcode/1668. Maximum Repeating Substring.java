class Solution {
    public int maxRepeating(String sequence, String word) {
        int res = 0;

        res = recurSive(sequence,word,word);

        return res;

    }

    public int recurSive(String sequence, String word,String cc){
        if(!sequence.contains(word)){
            return 0;
        }
        return recurSive(sequence,word.concat(cc),cc)+1;
    }
}



class Solution {
    public int maxRepeating(String sequence, String word) {
        int res = 0;

        int n = word.length();
        int m = sequence.length();

        int dp[] = new int[m+1];
        Arrays.fill(dp,0);

        int left =0;
        int right = n;

        while(right<=m){
            String temp = sequence.substring(left,right);
            if(temp.equals(word)){
                if(left!=0){
                    dp[right-1]=dp[left-1]+1;
                }
                else{
                    dp[right-1] = 1;
                }
            }
            res = Integer.max(res,dp[right-1]);
            right++;
            left++;

        }

        return res;   

    }

   
}