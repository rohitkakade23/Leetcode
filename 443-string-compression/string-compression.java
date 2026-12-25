class Solution {
    public int compress(char[] chars) {
        int write = 0;
        int read = 0;

        while(read < chars.length) {
            char currentChar = chars[read];
            int count = 0;

            //count consecutive occurrences of currentchar
            while(read < chars.length && chars[read] == currentChar) {
               read++;
               count++;
            }

            chars[write++] = currentChar;

            //write each digit of count if count>1
            if(count > 1) {
                for(char digit : Integer.toString(count).toCharArray()) {
                    chars[write++] = digit;
                }
            }
        }
        return write;
    }
}