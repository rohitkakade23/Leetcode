class Solution {
    public String reverseWords(String s) {
        StringBuilder ans = new StringBuilder();
        String reversed = new StringBuilder(s).reverse().toString();
        int n = reversed.length();

        for (int i = 0; i < n; i++) {
            StringBuilder word = new StringBuilder();

            while (i < n && reversed.charAt(i) != ' ') {
                word.append(reversed.charAt(i));
                i++;
            }

            word.reverse();
            if (word.length() > 0) {
                if (ans.length() > 0) {
                    ans.append(' ');
                }
                ans.append(word);
            }
        }

        return ans.toString();
    }
}
