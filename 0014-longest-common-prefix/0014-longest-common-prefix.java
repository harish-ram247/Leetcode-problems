class Solution {
    public String longestCommonPrefix(String[] strs) {
       for ( int index = 0; index < strs[0].length(); index++){
        char currentCharacter = strs[0].charAt(index);

        for(int stringIndex = 1; stringIndex < strs.length; stringIndex ++){
            if(index >= strs[stringIndex].length() || strs[stringIndex].charAt(index) != currentCharacter ){
                return strs[0].substring(0,index);
            }
        }
       }
       return strs[0];
    }
}