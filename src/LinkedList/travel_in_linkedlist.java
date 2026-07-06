package LinkedList;

import java.util.Scanner;

public class travel_in_linkedlist {
    static void displayrec(node head) {
        if (head == null) return;
        displayrec(head.next);
        System.out.print(head.val + " ");
    }
    //    static void display(node head) {
//        node temp = head;
//        while(temp != null){
//            System.out.print(temp.val + " ");
//            temp = temp.next;
//        }
//    }
    static void main() {
//        Scanner sc = new Scanner(System.in);

        node a = new node(10);
        node b = new node(45);
        node c = new node(88);
        node d = new node(55);

//        10 --> 11 --> 12

        a.next = b;
        b.next = c;
        c.next = d;

//        display(a);
//        displayrec(a);
        System.out.println(get(a , 2));

    }

    private static int get(node head, int idx) {
        node temp = head;
        for(int i = 1 ; i <= idx; i++){
            temp = temp.next;
        }
        return temp.val;
    }
}
