class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()){
            return "";

        }
        int[] required = new int[128];
        for(char ch : t.toCharArray()){
            required[ch]++;
        }
        int requiredCount = 0;

        for(int frequency : required){
            if(frequency > 0){
                requiredCount++;
            }
        }
        int[]window = new int[128];
        int left = 0, formed = 0; 
        int minLength = Integer.MAX_VALUE;
        int startIndex = 0;

        for(int right = 0; right<s.length(); right++){
            char current = s.charAt(right);
            window[current]++;

            if(required[current] > 0 && window[current] == required[current]){
                formed++;
            }
            while( formed == requiredCount){
                int currentLength = right - left +1;
                if(currentLength < minLength){
                    minLength = currentLength;
                    startIndex = left;
                }
                char leftChar = s.charAt(left);
                window[leftChar] --;
                if(required[leftChar] > 0 && window[leftChar] < required[leftChar]){
                    formed--;
                }
                left++;
                
            }
        }
        return minLength == Integer.MAX_VALUE ? "" : s.substring(startIndex, startIndex+minLength);
    }
}