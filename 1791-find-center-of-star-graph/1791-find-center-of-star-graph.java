class Solution {
    public int findCenter(int[][] edges) {
        int target1 = edges[0][0];
        int target2 = edges[0][1];
        int target = -1000000;
        int count = 0 ;
        for(int i =1;i<edges.length ; i++){
            if( edges[i][0] == target){
                target = edges[i][0] ;
            }else if( edges[i][1] == target){
                target = edges[i][1] ;
            }
            if(target1 == edges[i][0] && count == 0){
                target = target1 ;
                count++ ;
            }else if(target1 == edges[i][1] && count == 0){
                target = target1 ;
                count++ ;
            }else if(target2 == edges[i][0] && count == 0){
                target = target2 ;
                count++ ;
            }else if(target2 == edges[i][1] && count == 0){
                target = target2 ;
                count++ ;
            }
        }
        return target ;
    }
}