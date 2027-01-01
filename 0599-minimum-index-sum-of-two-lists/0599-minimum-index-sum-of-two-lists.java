class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        int n = list1.length;
        int m = list2.length;
        List<String> result = new ArrayList<>();
        for (int sum = 0; sum <= n + m - 2; sum++) {
            for (int i = 0; i <= sum; i++) {
                int j = sum - i;
                if (i < n && j < m && list1[i].equals(list2[j])) {
                    result.add(list1[i]);
                }
            }
            if (!result.isEmpty()) {
                return result.toArray(new String[0]);
            }
        }
        return new String[0];
    }
}