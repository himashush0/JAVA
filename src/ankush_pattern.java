public class ankush_pattern {
    static void main() {
        for(int i=0; i < 7; i++){

//            A
            for(int j = 0; j< 5; j++){
                if (i == 0 || j == 0 || j == 4 || i == 3 )
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.print("   ");

//            N
            for(int j = 0; j< 5; j++){
                if (j == 0 || j ==4 || j == i-1 )
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.print("   ");

//            K

            for(int j = 0; j< 5; j++){
                if (j == 0 || (j == 4-i && i < 4) || (j == i-2 && i > 3 ) )
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.print("   ");

//            U
            for(int j = 0; j< 5; j++){
                if (j == 0 || j == 4 || i == 6 )
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.print("   ");

//            S
            for(int j = 0; j< 5; j++){
                if (i == 0 || i == 3 || i == 6 || (j == 0 && i<3) || (j==4 && i>3) )
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.print("   ");
//          H

            for(int j = 0; j< 5; j++){
                if ( j == 0 || j == 4 || i == 3 )
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.print("   ");

            System.out.println();
        }
    }
}
