class Solution {
    public int[] sortArrayByParityII(int[] nums) {
         int count = 0;
         int counter = 1;
         int[] arr = new int[nums.length] ;
        for(int i=0; i<nums.length ;i++){
            if(nums[i] % 2 ==0){
                arr[count] = nums[i] ;
                count  = count +2 ;
            }else{
                arr[counter] = nums[i] ;
                counter = counter + 2 ;
            }
        }
        return arr;
    }
}