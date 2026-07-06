public class rh {

    static void method(int a , int b){
        int sum  = a + b;
        System.out.println(sum);
//        return sum;
    }
    static void method(float c , float d){
        float sum = c + d;
        System.out.println(sum);
//        return sum;
    }
    static void main() {
        method(7,8);
        method(4.1f,5.1f);
    }
}

