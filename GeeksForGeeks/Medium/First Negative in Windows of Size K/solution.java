class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        List<Integer> ans = new ArrayList<>();
        int n = arr.length;
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i<k-1; i++){
            if(arr[i]<0) q.add(i);
        }
        for(int i = k-1; i<n; i++){
            if(arr[i]<0)q.add(i);
            if(!q.isEmpty() && i-q.peek()>=k)q.poll();
            if(q.isEmpty()) ans.add(0);
            else ans.add(arr[q.peek()]);
        }
        return ans;
    }
}