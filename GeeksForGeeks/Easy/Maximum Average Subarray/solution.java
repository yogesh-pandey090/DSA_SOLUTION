class Solution {
    public int findMaxAverage(List<Integer> arr, int k) {
        int n = arr.size();
        int sum = 0, max = 0;
        int idx = 0;
        for (int i = 0; i < k; i++) {
            sum += arr.get(i);
        }
        max = sum;
        for (int i = k; i < n; i++) {
            sum = sum + arr.get(i) - arr.get(i-k);
            if (sum > max) {
                max = sum;
                idx = i - k + 1;
            }
            
        }
        return idx;
    }
}
