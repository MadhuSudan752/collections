package collections.com;
import java.util.Stack;

public class StackPrbl {
    public static void main(String[] args) {
        System.out.println(mt());

    }

    public static boolean mt() {
        Stack<Character> st = new Stack<>();
        String ch = "()";

        char[] i = ch.toCharArray();
        for (char c : i) {

            if (c == '{' || c == '[' || c == '(' || c == '<') {
                st.push(c);
            } else {
                if (st.isEmpty()) {
                    return false;
                }

                char top = st.pop();

                if (c == ']' && top != '[' || c == ')' && top != '(' || c == '}' && top != '{') {
                    return false;
                }

            }

        }

        boolean val=false;

        if (st.isEmpty()) {
            val= true;
        }
        return val;

    }

}
