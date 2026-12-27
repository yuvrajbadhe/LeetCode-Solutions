class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> arr = new ArrayList<>();
        Collections.sort(bulbs);
        for(int i =0; i <bulbs.size(); i++){
            int s = 0;
            int e = arr.size() -1;
            int count = 0;
            int mid = -1;
            while(s <=e){
                mid = s + (e - s) / 2;
                if(arr.get(mid).equals(bulbs.get(i))){
                    count++;
                    break;
                }else if(arr.get(mid) < bulbs.get(i)){
                    s = mid + 1;
                }else{
                    e = mid - 1;
                }
            }
            if(count == 0){
                arr.add(bulbs.get(i));
            }else{
                arr.remove(mid);
            }
        }
        return arr;
    }
}