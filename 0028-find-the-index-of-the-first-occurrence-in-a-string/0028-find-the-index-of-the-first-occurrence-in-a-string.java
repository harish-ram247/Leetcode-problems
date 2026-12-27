class Solution {
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();
        int[]lps = new int[m];
        
        int prefixLength = 0;
        int index = 1;
        while(index < m){
            if(needle.charAt(index) == needle.charAt(prefixLength)){
                prefixLength ++;
                lps[index] = prefixLength;
                index++;
            }else{
                if(prefixLength != 0){
                    prefixLength = lps[prefixLength - 1];
                }else{
                    lps[index] = 0;
                    index++;
                }
                
            }
        }
        int textIndex = 0;
        int patternIndex = 0;

        while(textIndex < n){
            if(haystack.charAt(textIndex) == needle.charAt(patternIndex)){
                textIndex++;
                patternIndex++;
                if(patternIndex == m){
                    return textIndex - m;
                }
            }else{
                if(patternIndex != 0){
                    patternIndex = lps[patternIndex - 1];
                }else{
                    textIndex ++;
                }
            }
        }
        return -1;
    }
}