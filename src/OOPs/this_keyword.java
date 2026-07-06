package OOPs;

public class this_keyword {
    public static class car{
        int seats;
        String name;
        double length;

        car(int seats , String name , double length){
            this.seats = seats;
            this.name = name;
            this.length = length;
        }

        void print(){
            System.out.print(name + " " + length + " " + seats);
        }
    }

    static void main() {
        car c = new car(7 , "Scorpio" , 5.99);
        c.print();
    }
}
