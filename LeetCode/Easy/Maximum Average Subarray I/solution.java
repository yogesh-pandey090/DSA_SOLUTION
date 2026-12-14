class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int sum=0,maxi=0;
        for(int i = 0; i<k; i++){
            sum=sum+nums[i];
        }
        maxi=sum;
        for(int i=k;i<n;i++){
            sum=sum+nums[i]-nums[i-k];
            maxi=Math.max(maxi,sum);
        }
        return (double)maxi/k;
    }
}