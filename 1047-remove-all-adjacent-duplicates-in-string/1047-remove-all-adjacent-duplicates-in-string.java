import java.util.Stack;

public class Solution {
    public static String removeDuplicates(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            if (st.empty()) {
                st.push(s.charAt(i));
                continue;
            }
            if (st.peek() == s.charAt(i)) {
                st.pop();
                continue;
            }
            st.push(s.charAt(i));
        }
        while (!st.empty()) {
            result.append(st.peek());
            st.pop();
        }
        result.reverse();
        return result.toString();
    }

    public static void main(String[] agrs) {
        String s = "azxxzy";

        System.out.println("Removed all Adjacent: " + removeDuplicates(s));

    }

}
