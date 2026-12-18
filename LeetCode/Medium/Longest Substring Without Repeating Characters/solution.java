class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length(), maxlen=0;
        Map<Character, Integer> mp = new HashMap<>();
        int i = 0; //for shrink 
        for(int j = 0; j<n; j++){
            mp.put(s.charAt(j), mp.getOrDefault(s.charAt(j),0)+1);
            while(mp.get(s.charAt(j))>1){
                //again Shrink
                mp.put(s.charAt(i),mp.get(s.charAt(i))-1);
                i++;
            }
            maxlen = Math.max(maxlen, j-i+1);
        }
        return maxlen;
    }
}