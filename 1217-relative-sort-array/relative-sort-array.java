class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int count = 0 ;
        for(int i = 0 ; i<arr2.length ; i++){
            for(int j =0 ; j<arr1.length ; j++){
                if(arr2[i] == arr1[j]){
                    int temp = arr1[j];
                    arr1[j] = arr1[count];
                    arr1[count] = temp ;
                    count++;
                }
            }
        }
        for(int i = count; i<arr1.length -1 ; i++){
            for(int j = i+1 ; j<arr1.length ; j++){
                if(arr1[i] > arr1[j]){
                    int temp = arr1[i];
                    arr1[i] = arr1[j];
                    arr1[j] = temp ;
                }
            }
        }
        return arr1 ;
    }
}