class Solution {
    public String convert(String s, int numRows) {
        if(numRows == 1 || numRows >= s.length()){
            return s;
        }
        StringBuilder result = new StringBuilder();
        int cycleLength = 2 * numRows - 2;
        for(int row = 0; row <numRows; row ++){
            for(int index = row; index < s.length(); index += cycleLength){
                result.append(s.charAt(index));
                int diagonalIndex = index + cycleLength - 2 * row;
                if(row != 0 && row != numRows-1 && diagonalIndex < s.length()){
                    result.append(s.charAt(diagonalIndex));
                }
            }
        }
        return result.toString();
    }
}