class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> answer =  new ArrayList<>();
        int wordLength = words[0].length();
        int wordCount = words.length;
        int totalLength = wordLength * wordCount;

        if(s.length() < totalLength){
            return answer;
        }
        HashMap<String, Integer> wordFrequency = new HashMap<>();
        for(String word : words){
            wordFrequency.put(word, wordFrequency.getOrDefault(word,0)+1);

        }
        for(int offset = 0; offset<wordLength; offset++){
            int left = offset;
            int count = 0;
            HashMap<String, Integer> windowFrequency = new HashMap<>();
            for(int right = offset; right + wordLength<=s.length(); right += wordLength){
                String currentWord = s.substring(right, right+wordLength);

                if(!wordFrequency.containsKey(currentWord)){
                    windowFrequency.clear();
                    count = 0;
                    left = right + wordLength;
                    continue;
                }
                windowFrequency.put(currentWord,windowFrequency.getOrDefault(currentWord, 0)+1);
                count++;

                while(windowFrequency.get(currentWord) > wordFrequency.get(currentWord)){
                    String leftWord = s.substring(left, left+wordLength);
                    windowFrequency.put(leftWord, windowFrequency.get(leftWord) - 1);
                    count--;
                    left+= wordLength;
                }
                if(count == wordCount){
                    answer.add(left);
                     String leftWord = s.substring(left, left+wordLength);
                    windowFrequency.put(leftWord, windowFrequency.get(leftWord) - 1);
                    count--;
                    left+= wordLength;
                }
            }
        }
        return answer;

    }
}