class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int maxi=0,sum=0;
        for(int i=0; i<k;i++){
            sum+=cardPoints[i];
        }
        maxi=sum;
        int i=k-1;
        int j =n-1;
        while(i>=0){
            sum+=cardPoints[j]-cardPoints[i];
            maxi=Math.max(sum,maxi);
            i--;
            j--;
        }
        return maxi;
    }
}