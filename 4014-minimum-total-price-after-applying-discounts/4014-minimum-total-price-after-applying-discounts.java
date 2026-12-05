class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        Arrays.sort(prices) ;
        Arrays.sort(discounts) ;
        int n = prices.length ;
        double sum = 0.00 ;
        int count1 = n-1;
        int count2 = 0;

        for(int i = discounts.length -1; i >= 0 ; i--){
            sum =sum + (prices[count1] * (100 - discounts[i]) / 100.0 );
            count1-- ;
            count2++ ;
            if(count2 == n){
                break ;
            }
        }
        if(count1 > -1){
            for(int i = count1 ; i>-1 ; i--){
                sum = sum + prices[i] ;
            }
        }
        return sum ;
    }
}