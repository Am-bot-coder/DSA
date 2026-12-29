class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character,Integer>map = new HashMap<>();
        int res = 0;
        int ctr = 0;
        int n = s.length();
        for(int i = 0;i<n;i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        Set<Character>mapkey = map.keySet();

        for(Character key:mapkey){
            int temp = map.get(key);
            if(temp%2==0){
                res+=temp;
            }
            else{
                ctr=1;
                if(temp/2 > 0){
                    int temp2 = temp/2;
                    res+= temp2*2;
                }
            }

        }
        return ctr==0?res:res+1;
    }
}