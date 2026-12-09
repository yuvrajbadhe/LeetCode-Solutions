// class Solution {
//     public boolean checkIfExist(int[] arr) {
//         Arrays.sort(arr) ;
//         int i = 0 ;
//         int j = arr.length -1 ;
//         while(i<j){
//             if(arr[j] == 2 * arr[i]){
//                 return true ;
//             }
//             if(arr[j] > arr[i] * 2){
//                 i++ ;
//             }else{
//                 j-- ;
//             }
//         }
//         return false ;
//     }
// }

class Solution {
    public boolean checkIfExist(int[] arr) {
        Arrays.sort(arr);
        for (int i = 0; i < arr.length; i++) {
            int target = arr[i] * 2;

            int index = INDEX(arr, target);

            if (index >= 0 && index != i) {
                return true;
            }
        }
        return false;
    }

    public int INDEX(int[] arr, int target) {
        int s = 0;
        int e = arr.length - 1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] > target) {
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return -1;
    }
}