class Solution {
    public int characterReplacement(String s, int k) {
        int left =0;
        int maxfreq =0;
        int maxlength = 0;
        HashMap<Character,Integer> count = new HashMap<>();
        for (int right = 0; right <s.length(); right++){
            char CurrentChar = s.charAt(right);
            count.put(CurrentChar , count.getOrDefault(CurrentChar, 0)+1);
            maxfreq=Collections.max(count.values());

            while((right-left+1)-maxfreq>k){
                count.put(s.charAt(left) , count.get(s.charAt(left))-1);
                left++;
                maxfreq=Collections.max(count.values());

            }
            if (right-left+1>maxlength){
                maxlength=right-left+1;
            }

        }
        return maxlength;

        
    }
}
