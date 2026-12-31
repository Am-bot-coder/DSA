class Solution {
    public boolean isPalindrome(String s) {
       StringBuilder str = new StringBuilder();
       for(int i=0;i<s.length();i++) {
            char temp = s.charAt(i);
            if(Character.isLetterOrDigit(temp)){
                if(Character.isLetter(temp)){
                    str.append(Character.toLowerCase(temp));
                }
                else{
                    str.append(temp);
                }
            }
       }
       StringBuilder temp = new StringBuilder(str);
        return temp.toString().equals(str.reverse().toString());
    }
}