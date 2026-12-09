class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums) ;
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;
        for(int i = nums.length -1 ; i>= 0; i-- ){
            max1 = nums[nums.length -1] ;
            if(max1 > nums[i] && nums[i] >= max2){
                max2 = nums[i] ;
            }
            if(max2 > nums[i] && nums[i] >= max3  ){
                max3 = nums[i];
                return max3 ;
            }
        }
        return max1 ;
    }
}