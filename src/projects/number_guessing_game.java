package projects;

import java.util.Scanner;

public class number_guessing_game {

    static void numguess(){
        Scanner sc = new Scanner(System.in);
        int number = 1 + (int)(100*Math.random());
        System.out.println("A number is chosen between 1 and 100.");
        System.out.println("You have " + 5 + " attempts to guess the correct number.");

        for( int i = 0 ; i < 5; i++){
            System.out.println(":: Guess a number :: ");
            int guess = sc.nextInt();

            if(guess == number) {
                System.out.println(":: congratulation ! you guess the number :: ");
                sc.close();

                return ;

            } else if (guess < number) {
                System.out.println("The given no is smaller than guess no ");

            } else {
                System.out.println("The given number is greater than the guess no ");
            }
        }
        System.out.println("You've exhausted all attempts. The correct number was: " + number);
        sc.close();
    }

    static void main() {
        numguess();
    }
}
