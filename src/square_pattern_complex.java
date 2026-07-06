public class square_pattern_complex {
    static void main() {

//        ==============Cross box =================

        for(int i = 0; i < 9 ; i++){
            for(int j = 0 ; j < 9 ; j++){
                if(i == 0 || i == 4 || i == 8 || j == 0 || j == 4 | j == 8 || j == i || j == 8-i )
                    System.out.print("*  ");
                else
                    System.out.print("   ");
            }

            System.out.println();
        }

//          1
//          1*2        this type of pattern
//          1*2*3
//          1*2*3*4

//        for(int i = 1 ; i <= 4; i++){
//            for(int j = 1; j <= i ; j++ ) {
//                System.out.print(j);
//                if( j < i )
//                    System.out.print("*");
//            }
//            System.out.println();
//        }

    }
}
