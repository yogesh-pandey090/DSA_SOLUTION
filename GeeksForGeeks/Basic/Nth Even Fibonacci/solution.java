class Solution {
    static int nthEvenFibonacci(int n) {
        // code here
        if(n==0)return 0;
        if(n==1)return 2;
        return nthEvenFibonacci(n-2)+4*nthEvenFibonacci(n-1);
    }
}