class Solution {
    public boolean checkPerfectNumber(int num) {
        int sum = 0 ;
        for(int i=2; i * i <= num; i++){
            if(num % i == 0){
                int n = num / i ;
                sum = sum + i + n ;
            }
        }
        if(sum+1 == num && num != 1){
            return true ;
        }
        return false ;
    }
}