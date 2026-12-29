class Solution {
    public int lengthOfLastWord(String s) {
        int stopper =1;
        int count = 0;
        for(int i =s.length() - 1 ; i>=0; i--){
            char ch =s.charAt(i) ;
            if(ch == ' ' && stopper >0){
                continue;
            }else if(ch == ' ' && stopper <0){
                break;
            }
            else{
                count++;
                stopper = -1 ;
            }
        }
        return count ;
    }
}