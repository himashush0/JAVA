import java.util.Scanner;
// ================Star pattern =========================
public class star_pattern {
    public static void main(String[] args) {
        int n ,m;
        Scanner sc = new Scanner(System.in);

//        System.out.print("Enter row : ");
//        m = sc.nextInt();

        System.out.print("Enter column : ");
        n = sc.nextInt();
//
//==============box printing ===================
//
//        for(int i = 0; i< n; i++){
//            for(int j = 0; j< n; j++) {
//                System.out.print(" * ");
//            }
//            System.out.println(" * ");
//        }

//================== cross printing =====================
//        for (int i = 0; i < n; i++){
//            for (int j = 0; j < n; j++){
//                if(i == j || (i+j == n - 1)){
//                    System.out.print("*");
//                }
//                else {
//                    System.out.print(" ");
//                }
//            }
//
//            System.out.println();
//        }


//=============== pyramid printing =================
//        for(int i = 0; i<=n; i++){
//            for(int j = 0; j<=n-i; j++){
//                System.out.println(" * ");
//            }
//            System.out.println(" ");
//        }

//============Hollow rectangle ===============
//        for ( int i = 0 ; i < m; i++){
//            for (int j = 0 ; j < n ; j++){
//                if ( i == 0 || i == m - 1 || j == 0 || j == n - 1 ){
//                    System.out.print(" * ");
//                }
//                else{
//                    System.out.print("   ");
//                }
//            }
//            System.out.println();
//        }

// =========== plus sign ==========================
//         for ( int i = 0 ; i < m ; i++){
//             for ( int j = 0 ; j < n ; j++){
//                 if (i == 2 || j == 2 ){
//                     System.out.print(" * ");
//                 }else{
//                     System.out.print("   ");
//                 }
//             }
//             System.out.println();
//         }

// ============ tilt square =============
//            for (int i = 1 ; i <= n ; i++ ){
//
//                for (int j = 1 ; j <= n-i ; j++){
//                    System.out.print(" ");
//                }
//
//                for (int j = 1 ;  j <= n ; j++){
//                    System.out.print("* ");
//                }
//
//                System.out.println();
//            }

//      ==============  Butterfly ==========================

        for (int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            for (int j = 1 ; j <= 2*(n-i); j++){
                System.out.print("  ");
            }

            for (int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        for (int i = n; i >= 1; i--){
            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            for (int j = 1 ; j <= 2*(n-i); j++){
                System.out.print("  ");
            }

            for (int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
