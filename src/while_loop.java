import java.util.Scanner;

public class while_loop {
    static void main() {
        int n;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number : ");
        n = sc.nextInt();

//        int i = 1;
//        while(i <= Math.sqrt(n)){
//            System.out.println(i);
//            i++;
//        }

//        count digits of number ::
//        if (n==0) n = 1;
//        int count = 0;
//        while(n!=0){
//            n /= 10;
//            count++ ;
//        }
//        System.out.println(count);

//sum of all digits which is given by user ::

        int sum = 0;
        while(n!=0){
            sum += n % 10;
            n /= 10;
        }
        System.out.println(sum);


    }
}
