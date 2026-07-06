import java.util.Scanner;

public class prime_composite {
    static void main() {
        int n;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter no : ");
        n = sc.nextInt();

//        for ( int i = 2; i<= n-1; i++){
//            if(n%i == 0){
//                System.out.println("composite");
//                break;
//            }else{
//                System.out.println("Prime");
//                break;
//            }

//        }

// this is efficient method to find prime or not

//        boolean flag = true;
//        for(int i = 0 ; i < Math.sqrt(n); i++){
//            if(n%2==0) {
//                flag = false;
//                break;
//            }
//        }
//        if(n == 1 ) System.out.println("neither composite nor prime :: ");
//        else if (flag = false) System.out.println("composite number");
//        else System.out.println("prime");

        for ( int i = 1 ; i <= Math.sqrt(n); i++){
            if (n % i == 0){
                System.out.println(i);
                if(i!=n/i) {
                    System.out.println(n / i);
                }
            }
        }
    }
}
