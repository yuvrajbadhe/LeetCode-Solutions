class Solution {
    public long gcdSum(int[] nums) {
        int n = nums.length;
        int num = 0;
        int[] gcd = new int[n];
        for(int i = 0; i < n; i++){
            num = Math.max(num, nums[i]);
            gcd[i] = GCD(nums[i], num);
        }
        Arrays.sort(gcd);
        int s = 0;
        int e = n - 1;
        long sumofgcd = 0;
        while(s < e){
            int num1 = gcd[s];
            int num2 = gcd[e];
            sumofgcd += GCD(num1, num2);
            s++;
            e--;
        }
        return sumofgcd;
    }
    public int GCD(int a, int b) {
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}