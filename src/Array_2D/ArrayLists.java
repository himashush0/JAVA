package Array_2D;

import java.util.ArrayList;

public class ArrayLists {
    static void main() {
        ArrayList<Integer> a  = new ArrayList<>();
        a.add(1);
        a.add(2);
        a.add(3);
        ArrayList<Integer> b  = new ArrayList<>();
        b.add(1);
        b.add(2);
        b.add(3);
        ArrayList<Integer> c  = new ArrayList<>();
        c.add(1);
        c.add(2);
        c.add(3);
        ArrayList<Integer> d  = new ArrayList<>();
        d.add(1);
        d.add(2);
        d.add(3);

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        arr.add(a);
        arr.add(b);
        arr.add(c);
        arr.add(d);

//        System.out.println(arr);

//        for(int i = 0; i<arr.size(); i++){
//            for(int j  = 0; j  < arr.get(i).size(); j++){
//                System.out.print(arr.get(i).get(j) + " ");
//            }
//            System.out.println();
//        }

//        by using for each loop :

        for(ArrayList<Integer> list : arr){
            for(int ele : list){
                System.out.print(ele + " ");
            }
            System.out.println();
        }
    }
}
