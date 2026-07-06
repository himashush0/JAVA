import java.util.Scanner;

public class permutation__combination {

    static int fact(int x){
        int f = 1;
        for(int i = 1; i <=x; i++){
            f *= i;
        }

        return f;
    }

    static void main() {
        int n , r;
         Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of 'n' : ");
        n = sc.nextInt();

        System.out.print("Enter value of 'r' : ");
        r = sc.nextInt();
//
//        int nfact = 1;
//        for(int i = 1; i <=n; i++){
//            nfact *= i;
//        }
//
//        int rfact = 1;
//        for(int i = 1; i <= r; i++){
//            rfact *= i;
//        }
//
//        int nrfact = 1;
//        for(int i = 1; i <= n-r; i++){
//            nrfact *= i;
//        }
//
//        int combination = nfact / (nrfact * r);
//        int permutation = nfact / nrfact ;
//
//        System.out.println("Permutation of P(" + n +"," + r +" )  : " + permutation );
//        System.out.println("Combination of C(" + n +"," + r +" )  : " + combination );

        int npr = fact(n)/fact(n-r);
        System.out.println(npr);

    }
}
