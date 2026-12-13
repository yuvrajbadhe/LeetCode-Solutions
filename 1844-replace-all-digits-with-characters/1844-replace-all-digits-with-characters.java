class Solution {
    public String replaceDigits(String s) {
        for(int i = 1 ; i<s.length() ; i = i+2 ){
            char ch1 = s.charAt(i-1) ;
            char ch2 = s.charAt(i);
            int num1 = ch2 - '0';
            int  num2= (int)ch1 ;
            char ans = (char)(num1 + num2) ;
            s = s.substring(0,i)+ ans +s.substring(i+1);
        }
        return s ;
    }
}