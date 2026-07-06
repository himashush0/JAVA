public class star_normal {
    static void main() {
        int n = 9 , m = 5;
        for(int i = 1; i <= n; i++){
            for(int j = 1 ; j <= m; j++){
                if(i == 1 || i == 9 || j == 1){
                    System.out.print("*  ");
                    }
                else{
                    System.out.print("   ");
                }
            }

            System.out.print("    ");

            for(int j = 1 ; j <= m; j++){
                if(j == 1 || i == 5 || j == 5){
                    System.out.print("*  ");
                }
                else{
                    System.out.print("   ");
                }
            }


            System.out.println();
        }
    }
}
