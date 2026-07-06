public class NITISH_PATTERN {
    static void main() {
        int x = 7;

        for(int i = 0; i < x; i++){

//            N
            for (int j = 0; j < 5; j++){
                if ( j == 0 || j == i-1 || j == 4)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }

            System.out.print("   ");

//            I
            for (int j = 0; j < 5; j++) {
                if (i == 0 || i == x - 1 || j == 2)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.print("    ");

//T
            for ( int j = 0 ; j < 5; j++){
                if (i == 0 || j == 2)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.print("   ");

            //            I
            for (int j = 0; j < 5; j++) {
                if (i == 0 || i == x - 1 || j == 2)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.print("    ");

            //            S
            for (int j = 0; j < 5; j++) {
                if (i == 0 || i == 3 || i == 6 || (j == 0 && i < 3 ) || (j == 4 && i >3 ) )
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.print("    ");

//            H
            for ( int j = 0; j < 5; j++){
                if ( i == 3 || j == 0 || j == 4)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.print("   ");



            System.out.println();
        }
    }
}
