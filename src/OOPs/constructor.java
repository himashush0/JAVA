package OOPs;

public class constructor {
    public static class car{
        int seats;
        String name;
        double length;
        car(int x , String s , double l){
             seats = x;
             name = s;
             length = l;
        }

        void print(){
            System.out.println(name + " " + length + " " + seats);
        }
    }

    static void main() {
        car c = new car(7 , "Scorpio" , 5.99);
        c.print();
    }
}
