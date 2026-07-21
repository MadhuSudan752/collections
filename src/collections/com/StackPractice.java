package collections.com;
import java.util.*;

public class StackPractice {
    public static void main(String[] args) {
        // StackPractice sp = new StackPractice();
        // extend the vector

        Stack<String> st = new Stack<>();
        st.push("Java Full Stack book");
        st.push("Mathmetics book");
        st.push("Science book");
        st.push("Social book");
        st.push("Hindhi book");
        st.push("madhu");
        st.push("English book");
        st.push("Telugu book");
        st.push("Knowledge book");
        st.push("Python Full Stack book");

        System.out.println(st);
        // System.out.println(st.peek());
        // System.out.println(st.pop());
        // System.out.println(st.search("madhu"));
        System.out.println(st.remove(4));
        

        Stack<Integer> s1 = new Stack<>();
        s1.push(null);
        s1.push(null);
        s1.push(null);
        System.out.println(s1);

    }

}
