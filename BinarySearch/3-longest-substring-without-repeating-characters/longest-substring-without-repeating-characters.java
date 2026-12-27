class Solution {
    public int lengthOfLongestSubstring(String s) {
       int l=0;
       int r=0;
       int ans = 0;
       HashSet<Character>HS = new HashSet<>();
       while(r<s.length()){
        while(HS.contains(s.charAt(r))){
            HS.remove(s.charAt(l));
            l++;
        }

        HS.add(s.charAt(r));
        ans = Math.max(ans,r-l+1);
        r++;
       }
        return ans;
    }
       
}