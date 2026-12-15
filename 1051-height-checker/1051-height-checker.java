class Solution {
    public int heightChecker(int[] heights) {
        int count = 0 ;
        int[] arr = new int[heights.length] ;
        for(int i = 0 ;i<heights.length ; i++){
            arr[i] = heights[i] ;
        }
        Arrays.sort(arr);
        for(int i =0; i<arr.length ; i++){
            int h1 = heights[i];
            int a1 = arr[i];
            if(heights[i] != arr[i]){
                count++ ;
            }
        }
        return count ;
    }
}