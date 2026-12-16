class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = score[i];
        }
        Arrays.sort(arr);
        for (int i = 0; i < n; i++) {
            int target = score[i];
            int s = 0;
            int e = n - 1;
            int idx = -1;

            while (s <= e) {
                int mid = s + (e - s) / 2;
                if (arr[mid] == target) {
                    idx = mid;
                    break;
                } else if (arr[mid] < target) {
                    s = mid + 1;
                } else {
                    e = mid - 1;
                }
            }
            score[i] = n - idx;
        }

        String[] str = new String[n];
        for (int i = 0; i < n; i++) {
            if (score[i] == 1) {
                str[i] = "Gold Medal";
            } else if (score[i] == 2) {
                str[i] = "Silver Medal";
            } else if (score[i] == 3) {
                str[i] = "Bronze Medal";
            } else {
                str[i] = String.valueOf(score[i]);
            }
        }
        return str;
    }
}