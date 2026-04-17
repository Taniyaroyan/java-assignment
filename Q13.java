public class Q13 {
    public static String compress(String s) {
        StringBuilder result = new StringBuilder();
        int i = 0;

        while (i < s.length()) {
            char current = s.charAt(i);
            int count = 0;

            // count consecutive same characters
            while (i < s.length() && s.charAt(i) == current) {
                count++;
                i++;
            }
            result.append(current).append(count);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(compress("aabcc")); // a2b1c2
        System.out.println(compress("aaabbb")); // a3b3
        System.out.println(compress("abcd"));   // a1b1c1d1
    }
}
