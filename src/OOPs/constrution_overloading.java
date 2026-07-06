package OOPs;

public class constrution_overloading {
    public static class car{
        int seats;
        String name;
        double length;
        int price;
        car(int x , String s , double l){
            seats = x;
            name = s;
            length = l;

        }
       car( String s , double l , int x , int p){
            seats = x;
            name = s;
            length = l;
            price = p;
        }

        void print(){
            System.out.println(name + " " + length + " " + seats);

        }
        void print1(){
            System.out.println(name + " " + length + " " + seats + " " + price);
        }
    }

    static void main() {
        car c = new car(7 , "Scorpio" , 5.99);
        c.print();
        car c1 = new car("alto" , 4.99 , 8,120000);
        c1.print1();
    }
}
