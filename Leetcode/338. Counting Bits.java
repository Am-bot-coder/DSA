class Solution {
    public int[] countBits(int n) {
        int res[] = new int[n+1];
        R(n,res);
        return res;       
        
    }

    public void R(int n , int res[]){
        int sum = 0;
        if(n<0){
            return;
        }
        int temp = n;
        while(n>0){
            sum+= n%2;
            n = n/2; 
                        
        }
        res[temp] = sum;
        R(temp-1,res);
    }
}


//Actual DP Approach->
class Solution {
    public int[] countBits(int n) {
        int res[] = new int[n+1];
        for(int i =1;i<=n;i++){
            res[i] = res[i/2]+i%2;
        }
        return res;        
    }    
}