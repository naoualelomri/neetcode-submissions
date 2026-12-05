class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        HashSet<Character> substring = new HashSet<>();
        int maxlength = 0;

        for (int right =0;right < s.length();right++){
            while (substring.contains(s.charAt(right))){
                substring.remove(s.charAt(left));
                left++;        
            }
            
                substring.add(s.charAt(right));
                if (maxlength <substring.size()){
                    maxlength=substring.size();
                }
                
            
        }
        return maxlength;
        
    }
}
