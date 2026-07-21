package collections.com;
import java.util.*;

public class Assignments {
    public static void main(String[] args) {

        Assignments asg = new Assignments();
        asg.deleteDuplicte();

    }

    public void sumAndAvg() {
        Vector<Integer> vc = new Vector<>();
        vc.add(4);
        vc.add(5);
        vc.add(0);
        vc.add(9);
        vc.add(8);
        vc.add(10);
        int sum = 0;
        float avg = 0;

        for (int i = 0; i < vc.size(); i++) {
            // System.out.println(vc.get(i));
            sum += vc.get(i);
        }
        avg = sum / vc.size();
        System.out.println(sum);
        System.out.println(avg);
    }

    public void evenSum() {
        Vector<Integer> vc = new Vector<>();
        vc.add(4);
        vc.add(5);
        vc.add(0);
        vc.add(9);
        vc.add(8);
        vc.add(10);
        int sum = 0;

        for (int i = 0; i < vc.size(); i++) {
            if (vc.get(i) % 2 == 0) {
                sum += vc.get(i);
            }

        }
        System.out.println(sum);

    }

    public void splitList() {
        Vector<Integer> vc = new Vector<>();
        Vector<Integer> vc1 = new Vector<>();

        vc.add(3);
        vc.add(5);
        vc.add(23);
        vc.add(13);
        vc.add(37);
        vc.add(2);
        vc.add(90);
        vc.add(51);
        vc.add(33);
        vc.add(30);

        for (int i = 0; i < vc.size() / 2; i++) {
            vc1.add(vc.get(i));

        }
        System.out.println(vc1);
        vc.removeAll(vc1);
        System.out.println(vc);
    }

    public void mergeLists() {
        ArrayList<Integer> al = new ArrayList<>();
        ArrayList<Integer> al1 = new ArrayList<>();
        al.add(3);
        al.add(5);
        al.add(23);
        al.add(13);
        al.add(37);
        al1.add(2);
        al1.add(90);
        al1.add(51);
        al1.add(33);
        al1.add(30);

        al.addAll(al1);
        System.out.println(al);

    }

    public void repeatedEle() {
        Vector<String> vs = new Vector<>();
        Vector<String> vs2 = new Vector<>();
        Vector<String> newList = new Vector<>();
        vs.add("madhusudan");
        vs.add("angrajpally");
        vs.add("bandri");
        vs.add("madhusudan");
        vs.add("chennru");
        vs.add("peddagudem");
        vs.add("madhusudan");
        vs.add("adilabad");
        vs.add("adilabad");
        vs.add("adilabad");
        vs.add("madhusudan");
        vs.add("angrajpally");
        vs.add("angrajpally");
        vs.add("madhusudan");

        vs2.addAll(vs);

        for (int i = 0; i < vs.size(); i++) {
            int count = 0;
            String name = new String();
            for (int j = 0; j < vs2.size(); j++) {
                if (vs.get(i).equals(vs2.get(j))) {
                    name = vs.get(i);
                    count++;
                }
            }

            if (count >= 2) {
                System.out.println(name + " " + " repeated count is " + count);
                newList.add(name);
                vs.removeAll(newList);

            }

        }

    }

    public void highestDuplicateEle() {
        ArrayList<Integer> ali = new ArrayList<>();
        ArrayList<Integer> ali2 = new ArrayList<>();
        ali.add(3);
        ali.add(5);
        ali.add(3);
        ali.add(13);
        ali.add(7);
        ali.add(2);
        ali.add(2);
        ali.add(2);
        ali.add(2);
        ali.add(9);
        ali.add(1);
        ali.add(9);
        ali.add(3);

        ali2.addAll(ali);
        int max = 0;
        int temp = 0;

        for (int i = 0; i < ali.size(); i++) {
            int count = 0;
            int value = 0;

            for (int j = 0; j < ali2.size(); j++) {
                if (ali.get(i).equals(ali2.get(j))) {
                    count++;
                    value = ali.get(i);
                }
            }
            if (count >= 2) {
                if (max < count) {
                    temp = value;
                    max = count;
                }
            }
        }
        System.out.println("highest repeated value is :" + temp + " times :" + max);

    }

    public void deleteDuplicte() {
        ArrayList<Integer> al = new ArrayList<>();
        ArrayList<Integer> al2 = new ArrayList<>();
        ArrayList<Integer> newList = new ArrayList<>();

        al.add(3);
        al.add(5);
        al.add(31);
        al.add(13);
        al.add(7);
        al.add(2);
        al.add(56);
        al.add(2);
        al.add(2);
        al.add(9);
        al.add(1);
        al.add(9);
        al.add(3);
        al2.addAll(al);
        System.out.println(al);
        for (int i = 0; i < al.size(); i++) {
            int count = 0;
            int value = 0;
            for (int j = 0; j < al2.size(); j++) {
                if (al.get(i).equals(al2.get(j))) {
                    count++;
                    value = al.get(i);
                }
            }
            if (count >= 2) {
                newList.add(value);
                al.removeAll(newList);

            }
        }
        System.out.println(al);

    }

    public void printCommonEle() {
        Vector<Integer> st = new Vector<>();
        Vector<Integer> st2 = new Vector<>();
        Vector<Integer> st3 = new Vector<>();

        st.add(1);
        st.add(2);
        st.add(7);
        st.add(34);
        st.add(7);
        st.add(7);
        st.add(3);
        st.add(5);
        st.add(5);

        st2.add(9);
        st2.add(7);
        st2.add(7);
        st2.add(2);
        st2.add(2);
        st2.add(2);
        st2.add(3);
        st2.add(3);
        st2.add(5);
        Vector<Integer> newList = new Vector<>();

        for (int i = 0; i < st.size(); i++) {

            for (int j = 0; j < st2.size(); j++) {
                if (st.get(i).equals(st2.get(j))) {
                    st3.add(st.get(i));
                    newList.add(st2.get(j));
                    st2.removeAll(newList);

                }

            }

        }
        System.out.println(st3);

    }

    public void primeNumber() {
        LinkedList<Integer> lk = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enetr the number for prime numbers until number");
        int num = sc.nextInt();
        for (int number = 1; number <= num; number++) {
            int count = 0;
            for (int i = 1; i <= number; i++) {
                if (number % i == 0) {
                    count++;
                }
            }
            if (count == 2) {
                System.out.print(number + " ");
                lk.add(number);
            }

        }
        System.out.println(lk);
        System.out.println(lk.size());

        // single number
        // int count=0;
        // for(int i=1;i<=num;i++){
        // if(num%i==0){
        // count++;
        // }
        // }
        // if(count==2){
        // System.out.println("prime");
        // }else{
        // System.out.println("not prime");
        // }
        sc.close();
    }

    public void listToArray() {
        ArrayList<Integer> ai = new ArrayList<>();
        ai.add(1);
        ai.add(2);
        ai.add(3);
        ai.add(4);
        ai.add(5);

        int[] arr = new int[ai.size()];

        for (int i = 0; i < ai.size(); i++) {
            arr[i] = ai.get(i);
        }

        for (int num = 0; num < arr.length; num++) {
            System.out.print(arr[num] + " ");
        }
        System.err.println(ai);

    }
}
