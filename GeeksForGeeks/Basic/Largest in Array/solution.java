class Solution {
    public static int largest(int[] arr) {
        // code here
        return hel(arr, 0, arr[0]);
    }
    public static int hel(int arr[], int i, int max){
        if(i==arr.length)return max;
        if(arr[i]>max){
            max = arr[i];
        }
        return hel(arr,i+1,max);
    }
}
