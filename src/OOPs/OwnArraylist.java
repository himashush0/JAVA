package OOPs;

class Arraylist{
    int [] arr;
    int index = 0;
    int size = 0;
    Arraylist(int capacity){
        arr = new int [capacity];
    }
    void add(int ele){
        arr[index++] = ele;
        size++;
    }
    int capacity(){
        return arr.length;
    }
    int get(int index){
        return arr[index];
    }
    void display(){
        for(int elem : arr){
            System.out.print(arr[elem]);
        }
        System.out.println();
    }
}
public class OwnArraylist {
    static void main() {
        Arraylist arr = new Arraylist(100);
        arr.add(10);
        arr.add(22);
        arr.add(30);
        System.out.println(arr.get(1));
        System.out.println(arr.capacity());

    }
}
