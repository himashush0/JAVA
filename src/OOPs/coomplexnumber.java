package OOPs;

class complexnumber{
    int x ;
    int y;
    complexnumber(int x , int y){
        this.x = x;
        this.y = y;
    }
    void print(){
        if( y >= 0) System.out.println(x + " + " + y + "i");
        else System.out.println(x + " - " +(-y) + "i");
    }
}
public class coomplexnumber {
    static void main() {
        complexnumber  c1 = new complexnumber(8,-5);
        complexnumber c2 = new complexnumber(2 , 7);
        c1.print();
        c2.print();
    }
}
