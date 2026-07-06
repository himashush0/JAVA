package LinkedList;
class node{
    int val;
    node next;

    node(int val){
        this.val = val;
    }
}

public class linkedlist {

    static void main() {
        node a = new node(10);
//        a.val = 10;
        node b = new node(20);
//        b.val = 11;
        node c = new node(80);
//        c.val = 12;
        node d = new node(88);

//        10 --> 11 --> 12

        a.next = b;
        b.next = c;
        c.next = d;

        System.out.println(a.next);
        System.out.println(a);
        System.out.println(b);
        System.out.println(b.next.next.val);
        System.out.println(c);
        System.out.println(d);

    }


}
