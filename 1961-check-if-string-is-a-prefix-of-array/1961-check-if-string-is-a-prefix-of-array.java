class Solution {
    public boolean isPrefixString(String s, String[] words) {
   StringBuilder temp = new StringBuilder();

        for (int i = 0; i < words.length; i++) {

            temp.append(words[i]);

            if (temp.toString().equals(s)) {
                return true;
            }

            if (temp.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}