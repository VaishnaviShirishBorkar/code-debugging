public class Substring {
    public static boolean allUnique(String s, int start, int end) {
        boolean[] chars = new boolean[256]; // ASCII size
        for (int i = start; i < end; i++) {
            char c = s.charAt(i);
            if (chars[c]) {
                return false; 
            }
            chars[c] = true;
        }
        return true;
    }

    public static int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int maxLength = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                if (allUnique(s, i, j)) {
                    maxLength = Math.max(maxLength, j - i);
                }
            }
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String s1 = "abcabcbb";
        String s2 = "bbbbb";

        System.out.println("Input: " + s1 + " -> " + lengthOfLongestSubstring(s1)); // 3
        System.out.println("Input: " + s2 + " -> " + lengthOfLongestSubstring(s2)); // 1
    }
}
