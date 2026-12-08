class Solution {
    public int lengthOfLastWord(String s) {


        s = s.trim();

        int last_index = s.lastIndexOf(" ");

        String last_word = s.substring(last_index+1);

        return last_word.length();       
    }
}