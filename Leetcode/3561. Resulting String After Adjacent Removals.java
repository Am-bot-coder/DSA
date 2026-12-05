class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder str = new StringBuilder(s);
        
        int ptr = 0;
        while(ptr<n-1 && ptr<str.length()-1){
            if(Math.abs(str.charAt(ptr+1) -str.charAt(ptr))==1 || Math.abs(str.charAt(ptr+1) -str.charAt(ptr))==25){
                str.deleteCharAt(ptr);
                str.deleteCharAt(ptr);
                if(ptr!=0){
                    ptr--;
                }
            }
            else{
                ptr++;
            }
        }
        return str.toString();
    }
}