class Solution {
    public String reversePrefix(String word, char ch) {
        int index = -1;
        for(int i =0; i<word.length(); i++){
            if(word.charAt(i)==ch){
                index = i;
                break;
            }
        }
        if(index == -1){
            return word;
        }
     char[] arr = word.toCharArray();

        int x = 0, y = index;

        while (x < y) {

            char temp = arr[x];
            arr[x] = arr[y];
            arr[y] = temp;

            x++;
            y--;
        }

        return new String(arr);
    }
}