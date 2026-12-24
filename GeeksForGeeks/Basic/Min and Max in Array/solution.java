class Solution {
    int min;
    int max;
    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here
        min=arr[0];
        max=arr[0];
        hel(arr, 0);
        
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(min);
        ans.add(max);
        return ans;
    } 
       void hel(int arr[], int idx){
            if(idx==arr.length)return;
            max = Math.max(max, arr[idx]);
            min = Math.min(min, arr[idx]);
            hel(arr, idx+1);
        
    }
}
