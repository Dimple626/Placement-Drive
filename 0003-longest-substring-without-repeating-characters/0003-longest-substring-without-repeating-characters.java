class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        if(n<=1) return n;
        HashSet<Character> set=new HashSet<>();
        int left=0;
        int maxi=1;
        for(int i=0;i<s.length();i++){
            while(set.contains(s.charAt(i))){
                set.remove(s.charAt(left));
                left++;
            }
            maxi=Math.max(maxi,i-left+1);
            set.add(s.charAt(i));
        }
        return maxi;
    }
}