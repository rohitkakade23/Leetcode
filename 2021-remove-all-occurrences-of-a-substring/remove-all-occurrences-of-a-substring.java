class Solution {
    public String removeOccurrences(String s, String part) {
        StringBuilder sb = new StringBuilder();
        int m = part.length();

        for(int i = 0; i < s.length(); i++) {
            sb.append(s.charAt(i));

            if(sb.length() >= m) {
                boolean match = true;
                for(int j = 0; j < m; j++) {
                    if(sb.charAt(sb.length() - m + j) != part.charAt(j)) {
                        match = false;
                        break;
                    }
                }
                if(match) {
                    sb.setLength(sb.length() - m);
                }
            }
        }
        return sb.toString();
    }
}