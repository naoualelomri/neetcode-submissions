class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int left =0;
        HashMap<Character,Integer> window = new HashMap<>();
        HashMap<Character,Integer> target = new HashMap<>();
        for (int i=0 ; i<s1.length();i++){
            char c = s1.charAt(i);
            target.put(c, target.getOrDefault(c,0)+1);
        }
        for (int right =0 ; right <s2.length();right++){
                window.put(s2.charAt(right),window.getOrDefault(s2.charAt(right), 0)+1);
                
                if(right-left+1>s1.length()){
                    char outgoing = s2.charAt(left);

                    window.put(outgoing,window.get(outgoing)-1);
                    int freq=window.get(outgoing);
                    if(freq==0){
                        window.remove(outgoing);
                    }
                    
                    left++;
                }
                if (window.equals(target)){
                    return true;
                }

        }
        return false;
        
    }
}
