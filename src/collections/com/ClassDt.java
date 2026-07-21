package collections.com;
import java.util.*;

public class ClassDt {

    int rollNo;
    String name = new String();
    int idNo;

    public ClassDt(int rollNo, String name, int idNo) {
        this.rollNo = rollNo;
        this.name = name;
        this.idNo = idNo;
    }

    public static void main(String[] args) {
        List<ClassDt> clg = new ArrayList<>();
        clg.add(new ClassDt(1234, "madhusudan", 12334));
        clg.add(new ClassDt(123, "sudan", 12334));

        for (ClassDt obj : clg) {

            System.out.println(obj.name);
        }

        // practice

        Vector<SetPractice> st = new Vector<>();
        // Vector<String> st1 = new Vector<>();
        st.add(new SetPractice("madhuasudan"));
        st.add(new SetPractice("sudanmadhu"));

        System.out.println(st);
        System.out.println(st.capacity());
        System.out.println(st.size());
        for (SetPractice setPractice : st) {
            System.err.println(setPractice.name);

        }

    }
}
