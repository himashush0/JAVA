package LinkedList;

class Linkedlist{
    node head;
    node tail;
    int size;

//   to get an element at any index

    int get(int idx) {
        node temp = head;
        for(int i = 1 ; i <= idx; i++){
            temp = temp.next;
        }
        return temp.val;
    }

//   to search element in the list

    int search(int val){
        if(head == null) return -1;
        int idx = 0;
        node temp = head;
        while (temp != null){
            if(temp.val == val) return idx;
            temp = temp.next;
            idx++;
        }
        return -1;
    }

//    to Add an element at head

    void addAtHead(int val) {
        node temp = new node(val);
        if (head == null) head = tail = temp;
        else {
            temp.next = head;
            head = temp;
        }
        size++;
    }

//    to Add an element at tail

    void addAtTail(int val){
        node temp = new node(val);
        if (tail == null) head = tail = temp;
        else {
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

//    to display all the element present in the linkedlist

    void display() {
        if(head == null ) return;
        node temp = head;
        while(temp != null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

//    to delete an element from head

    void deleteAtHead() {
        if(head == null){
            System.out.println("List is Empty");
        }
        head = head.next;
        size--;
    }

//    to insert an element at any index

    void insert(int val , int idx) {
        if(idx < 0 || idx > size) System.out.println("Invalid Index !");
        else if(idx == 0) addAtHead(val);
        else if(idx == size) addAtTail(val);
        else{
            node temp = head;
            for (int i = 1; i < idx; i++){
                temp = temp.next;
            }
            node t = new node(val);
            t.next = temp.next;
            temp.next = t;
            size++;
        }
    }
}

public class linked_list_data_structure {
    static void main() {
        Linkedlist ll = new Linkedlist();

        ll.addAtHead(70);
        ll.addAtTail(10);
        ll.addAtTail(20);
        ll.addAtTail(30);
        ll.addAtTail(50);
        ll.addAtHead(80);
        ll.addAtTail(90);
        ll.display();

        ll.deleteAtHead(); ll.display();

        System.out.println(ll.search(50));
        System.out.println(ll.size);

        ll.insert(89 , 4); ll.display();

        System.out.println(ll.size);
        System.out.println(ll.get(4));
    }
}
