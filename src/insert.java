import java.util.Scanner;

public class insert {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number : ");
        double a = sc.nextDouble();

        if(a >= 0  || a <= 0)
            System.out.println("This number is integer :: ");
        else
            System.out.println("This is not a integer :: ");
    }
}
