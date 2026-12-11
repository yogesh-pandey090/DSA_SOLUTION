class Solution {
    int countPairs(int arr[], int target) {
        // code here
        Map<Integer,Integer>mp = new HashMap<>();
        int ans = 0;
        for(int i = 0; i<arr.length; i++){
            int rem = target-arr[i];
            if(mp.containsKey(rem)){
                ans+=mp.get(rem);
            }
            mp.put(arr[i],mp.getOrDefault(arr[i],0)+1);
        }
        return ans;
    }
}