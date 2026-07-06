public class hello {
    static void main() {
        int x = 5646;
        int rev = 0;
        while( x != 0){
            int num = x%10;
            rev = rev *10+num;
            x/=10;
        }
        System.out.print(rev);
    }
}
