class Solution {
    public int search(int arr[], int x) {
        // code here
        return hel(arr, 0, x);
    }
    static int hel(int arr[], int idx, int x){
        if(idx==arr.length)return -1;
        if(arr[idx]==x)return idx;
        return hel(arr, idx + 1, x);
    }
}
