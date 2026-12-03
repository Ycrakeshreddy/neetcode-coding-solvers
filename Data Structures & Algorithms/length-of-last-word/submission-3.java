class Solution {
    public int lengthOfLastWord(String s) {


        s = s.trim();

        int last_index = s.lastIndexOf(" ");


        String lastword = s.substring(last_index+1);


        return lastword.length();
        
    }
}