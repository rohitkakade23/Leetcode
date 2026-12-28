import java.util.Arrays;

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        if (n1 > n2) {
            return false;
        }

        char[] target = s1.toCharArray();
        Arrays.sort(target);

        for (int i = 0; i <= n2 - n1; i++) {
            char[] window = s2.substring(i, i + n1).toCharArray();
            Arrays.sort(window);
            if (Arrays.equals(target, window)) {
                return true;
            }
        }
        return false;
    }
}
