class Solution {
    public String replaceDigits(String s) {
        
        StringBuilder str = new StringBuilder(s);
        int n = s.length();
        char temp =s.charAt(0);
        for(int i=0;i<n;i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
               str.setCharAt(i,(char)(temp + Character.getNumericValue(c)));
            }
            temp = c;
        }

        return str.toString();
    }
}