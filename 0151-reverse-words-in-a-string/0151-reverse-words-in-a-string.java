class Solution {
    public String reverseWords(String s) {
        StringBuilder ans = new StringBuilder();
        int index = s.length() - 1;

        while(index >= 0){
            while(index >= 0 && s.charAt(index) == ' '){
                index --;
            }
            if(index < 0){
                break;
            }
            int end = index;
            while(index >= 0 && s.charAt(index) != ' '){
                index -- ;
            }
            ans.append(s.substring(index + 1, end + 1));
            ans.append(" ");
        }
        if(ans.length() > 0){
            ans.deleteCharAt(ans.length() - 1);
        }
        return ans.toString();
    }
}