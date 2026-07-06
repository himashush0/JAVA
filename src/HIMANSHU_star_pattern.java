public class HIMANSHU_star_pattern {
    public static void main(String[] args) {

        int h = 7;

        for (int i = 0; i < h; i++) {

            // H
            for (int j = 0; j < 5; j++) {
                if (j == 0 || j == 4 || i == 3)
                    System.out.print("H ");
                else
                    System.out.print("  ");
            }
            System.out.print("    "); // spacing

            // I
            for (int j = 0; j < 5; j++) {
                if (i == 0 || i == h - 1 || j == 2)
                    System.out.print("I ");
                else
                    System.out.print("  ");
            }
            System.out.print("    ");

            // M
            for (int j = 0; j < 5; j++) {
                if (j == 0 || j == 4 || (i <= 2 && (j == i || j == 4 - i)))
                    System.out.print("M ");
                else
                    System.out.print("  ");
            }
            System.out.print("    ");

            // A
            for (int j = 0; j < 5; j++) {
                if ((i == 0 && j > 0 && j < 4) || (i == 3) || (j == 0 && i > 0) || (j == 4 && i > 0))
                    System.out.print("A ");
                else
                    System.out.print("  ");
            }
            System.out.print("    ");

            // N
            for (int j = 0; j < 5; j++) {
                if (j == 0 || j == 4 || j == i-1)
                    System.out.print("N ");
                else
                    System.out.print("  ");
            }
            System.out.print("    ");

            // S
            for (int j = 0; j < 5; j++) {
                if (i == 0 || i == 3 || i == h - 1 || (j == 0 && i < 3) || (j == 4 && i > 3))
                    System.out.print("S ");
                else
                    System.out.print("  ");
            }
            System.out.print("    ");

            // H
            for (int j = 0; j < 5; j++) {
                if (j == 0 || j == 4 || i == 3)
                    System.out.print("H ");
                else
                    System.out.print("  ");
            }
            System.out.print("    ");

            // U
            for (int j = 0; j < 5; j++) {
                if ((j == 0 || j == 4) && i != 6 || (i == 6 && j > 0 && j < 4))
                    System.out.print("U ");
                else
                    System.out.print("  ");
            }

            System.out.print("         ");

            for (int j = 0; j < 5; j++) {
                if (j == 0 ||(j==4-i && i < 4)||(j == i-2 && i >3))
                    System.out.print("K ");
                else
                    System.out.print("  ");
            }

            System.out.print("    ");

            for (int j = 0; j < 5; j++) {
                if ((j == 0 || j == 4) && i != 6 || (i == 6 && j > 0 && j < 4))
                    System.out.print("U ");
                else
                    System.out.print("  ");
            }

            System.out.print("    ");

            // M
            for (int j = 0; j < 5; j++) {
                if (j == 0 || j == 4 || (i <= 2 && (j == i || j == 4 - i)))
                    System.out.print("M ");
                else
                    System.out.print("  ");
            }
            System.out.print("    ");

            // A
            for (int j = 0; j < 5; j++) {
                if ((i == 0 && j > 0 && j < 4) || (i == 3) || (j == 0 && i > 0) || (j == 4 && i > 0))
                    System.out.print("A ");
                else
                    System.out.print("  ");
            }
            System.out.print("    ");

            // R
            for (int j = 0; j < 5; j++) {
                if (i == 0||i==3 || j == 0 || j == i-2||(j == 4 && i<3))
                    System.out.print("R ");
                else
                    System.out.print("  ");
            }
            System.out.print("    ");

            System.out.println();
        }
    }
}

